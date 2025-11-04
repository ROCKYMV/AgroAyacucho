package com.example.agroayacucho.ui.cultivos

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.agroayacucho.databinding.FragmentCultivosBinding
import com.example.agroayacucho.databinding.ItemMiCultivoBinding
import com.example.agroayacucho.data.local.AppDatabase
import com.example.agroayacucho.data.local.MiCultivoEntity
import kotlinx.coroutines.launch
import java.util.*

class CultivosFragment : Fragment() {
    private var _binding: FragmentCultivosBinding? = null
    private val binding get() = _binding!!
    private lateinit var database: AppDatabase
    private var cultivosList = mutableListOf<MiCultivoEntity>()
    private lateinit var adapter: MisCultivosAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCultivosBinding.inflate(inflater, container, false)
        database = AppDatabase.getDatabase(requireContext())
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = MisCultivosAdapter(cultivosList) { cultivo ->
            eliminarCultivo(cultivo)
        }
        binding.recyclerMisCultivos.layoutManager = LinearLayoutManager(context)
        binding.recyclerMisCultivos.adapter = adapter

        cargarCultivos()

        binding.btnAgregarCultivo.setOnClickListener {
            mostrarFormulario()
        }

        binding.btnGuardarCultivo.setOnClickListener {
            guardarNuevoCultivo()
        }

        binding.btnCancelarFormulario.setOnClickListener {
            binding.layoutFormulario.visibility = View.GONE
        }

        binding.etFechaSiembra.setOnClickListener {
            mostrarDatePicker()
        }
    }

    private fun cargarCultivos() {
        lifecycleScope.launch {
            cultivosList.clear()
            cultivosList.addAll(database.cultivosDao().getTodos())
            adapter.notifyDataSetChanged()

            binding.tvSinCultivos.visibility =
                if (cultivosList.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun mostrarFormulario() {
        binding.layoutFormulario.visibility = View.VISIBLE
        limpiarFormulario()
    }

    private fun mostrarDatePicker() {
        val calendar = Calendar.getInstance()
        DatePickerDialog(
            requireContext(),
            { _, year, month, day ->
                val fecha = String.format("%02d/%02d/%d", day, month + 1, year)
                binding.etFechaSiembra.setText(fecha)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun guardarNuevoCultivo() {
        val nombre = binding.etNombreCultivo.text.toString()
        val fecha = binding.etFechaSiembra.text.toString()
        val area = binding.etArea.text.toString()
        val ubicacion = binding.etUbicacion.text.toString()
        val notas = binding.etNotas.text.toString()

        if (nombre.isEmpty() || fecha.isEmpty()) {
            binding.tvError.visibility = View.VISIBLE
            binding.tvError.text = "Complete los campos obligatorios"
            return
        }

        val cultivo = MiCultivoEntity(
            nombre = nombre,
            fechaSiembra = fecha,
            area = area,
            ubicacion = ubicacion,
            notas = notas
        )

        lifecycleScope.launch {
            database.cultivosDao().insertar(cultivo)
            cargarCultivos()
            binding.layoutFormulario.visibility = View.GONE
            limpiarFormulario()
        }
    }

    private fun eliminarCultivo(cultivo: MiCultivoEntity) {
        lifecycleScope.launch {
            database.cultivosDao().eliminar(cultivo)
            cargarCultivos()
        }
    }

    private fun limpiarFormulario() {
        binding.etNombreCultivo.text?.clear()
        binding.etFechaSiembra.text?.clear()
        binding.etArea.text?.clear()
        binding.etUbicacion.text?.clear()
        binding.etNotas.text?.clear()
        binding.tvError.visibility = View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class MisCultivosAdapter(
    private val cultivos: List<MiCultivoEntity>,
    private val onDelete: (MiCultivoEntity) -> Unit
) : RecyclerView.Adapter<MisCultivosAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemMiCultivoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMiCultivoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cultivo = cultivos[position]
        holder.binding.apply {
            tvNombreCultivo.text = cultivo.nombre
            tvFechaSiembra.text = "Sembrado: ${cultivo.fechaSiembra}"
            tvAreaCultivo.text = "Área: ${cultivo.area}"
            tvUbicacionCultivo.text = "📍 ${cultivo.ubicacion}"
            if (cultivo.notas.isNotEmpty()) {
                tvNotas.text = "📝 ${cultivo.notas}"
                tvNotas.visibility = View.VISIBLE
            } else {
                tvNotas.visibility = View.GONE
            }

            btnEliminar.setOnClickListener {
                onDelete(cultivo)
            }
        }
    }

    override fun getItemCount() = cultivos.size
}