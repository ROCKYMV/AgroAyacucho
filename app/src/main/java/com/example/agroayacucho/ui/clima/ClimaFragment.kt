package com.example.agroayacucho.ui.clima

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.agroayacucho.databinding.FragmentClimaBinding

class ClimaFragment : Fragment() {
    private var _binding: FragmentClimaBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentClimaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Datos de ejemplo (sin API por ahora)
        mostrarDatosEjemplo()

        binding.btnActualizar.setOnClickListener {
            mostrarDatosEjemplo()
        }
    }

    private fun mostrarDatosEjemplo() {
        binding.progressBar.visibility = View.VISIBLE

        // Simular carga
        binding.root.postDelayed({
            binding.tvUbicacion.text = "Ayacucho"
            binding.tvTemperatura.text = "15°C"
            binding.tvDescripcion.text = "Parcialmente nublado"
            binding.tvHumedad.text = "Humedad: 65%"

            binding.tvPronostico.text = """
                Pronóstico 3 días:
                
                Día 1: 🌡️ 12°C - 18°C
                ☁️ Nublado
                
                Día 2: 🌡️ 10°C - 16°C
                🌧️ Lluvias ligeras
                
                Día 3: 🌡️ 13°C - 19°C
                ☀️ Soleado
            """.trimIndent()

            binding.tvRecomendaciones.text = """
                🌾 RECOMENDACIONES:
                
                ✅ Temperatura óptima para cultivos.
                ✅ Humedad adecuada.
                💡 Buen momento para siembra de papa y quinua.
            """.trimIndent()

            binding.progressBar.visibility = View.GONE
        }, 1000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}