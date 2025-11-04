package com.example.agroayacucho.ui.conocimiento

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.agroayacucho.databinding.FragmentConocimientoBinding
import com.example.agroayacucho.databinding.ItemCultivoBinding
import com.example.agroayacucho.data.models.Cultivo
import com.example.agroayacucho.data.repository.CultivosRepository

class ConocimientoFragment : Fragment() {
    private var _binding: FragmentConocimientoBinding? = null
    private val binding get() = _binding!!

    private val cultivos = CultivosRepository.obtenerCultivosAyacucho()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentConocimientoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.recyclerCultivos.layoutManager = LinearLayoutManager(context)
        binding.recyclerCultivos.adapter = CultivosAdapter(cultivos) { cultivo ->
            mostrarDetalle(cultivo)
        }
    }

    private fun mostrarDetalle(cultivo: Cultivo) {
        binding.layoutDetalle.visibility = View.VISIBLE
        binding.tvDetalleTitulo.text = "${cultivo.nombre} (${cultivo.nombreQuechua})"

        var detalle = "📍 Altura: ${cultivo.alturaOptima}\n"
        detalle += "📅 Época: ${cultivo.epoca}\n"
        detalle += "⏱️ Duración: ${cultivo.duracion}\n\n"
        detalle += "📖 ${cultivo.descripcion}\n\n"
        detalle += "🦠 Enfermedades comunes:\n"
        cultivo.enfermedadesComunes.forEach { detalle += "• $it\n" }
        detalle += "\n💡 Consejos:\n"
        cultivo.consejos.forEach { detalle += "✓ $it\n" }

        binding.tvDetalleContenido.text = detalle

        binding.btnCerrarDetalle.setOnClickListener {
            binding.layoutDetalle.visibility = View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class CultivosAdapter(
    private val cultivos: List<Cultivo>,
    private val onClick: (Cultivo) -> Unit
) : RecyclerView.Adapter<CultivosAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemCultivoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCultivoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cultivo = cultivos[position]
        holder.binding.apply {
            tvNombre.text = cultivo.nombre
            tvNombreQuechua.text = cultivo.nombreQuechua
            tvAltitud.text = cultivo.alturaOptima
            tvEpoca.text = "Época: ${cultivo.epoca}"

            root.setOnClickListener { onClick(cultivo) }
        }
    }

    override fun getItemCount() = cultivos.size
}