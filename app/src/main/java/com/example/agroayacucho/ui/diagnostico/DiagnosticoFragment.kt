package com.example.agroayacucho.ui.diagnostico

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.agroayacucho.databinding.FragmentDiagnosticoBinding
import com.example.agroayacucho.data.repository.CultivosRepository

class DiagnosticoFragment : Fragment() {
    private var _binding: FragmentDiagnosticoBinding? = null
    private val binding get() = _binding!!

    private val enfermedades = CultivosRepository.obtenerEnfermedadesComunes()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDiagnosticoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnDiagnosticar.setOnClickListener {
            realizarDiagnostico()
        }
    }

    private fun realizarDiagnostico() {
        val cultivo = binding.spinnerCultivo.selectedItem?.toString() ?: ""
        val sintomas = binding.etSintomas.text.toString().lowercase()

        if (cultivo.isEmpty() || sintomas.isEmpty()) {
            binding.tvResultado.text = "⚠️ Completa todos los campos"
            binding.tvResultado.visibility = View.VISIBLE
            return
        }

        binding.progressBarDiagnostico.visibility = View.VISIBLE

        // Simular procesamiento IA
        binding.root.postDelayed({
            val resultado = diagnosticarConIA(cultivo, sintomas)
            mostrarResultado(resultado)
            binding.progressBarDiagnostico.visibility = View.GONE
        }, 1500)
    }

    private fun diagnosticarConIA(cultivo: String, sintomas: String): DiagnosticoResult {
        var mejorCoincidencia: Pair<String, Int> = "" to 0
        var tratamientoSugerido = ""
        val sintomasUsuario = sintomas.split(" ", ",", ".")

        for (enfermedad in enfermedades) {
            if (!enfermedad.cultivo.contains(cultivo, ignoreCase = true) &&
                cultivo != "Todos") continue

            var coincidencias = 0
            for (sintoma in enfermedad.sintomas) {
                for (palabraUsuario in sintomasUsuario) {
                    if (sintoma.contains(palabraUsuario, ignoreCase = true) ||
                        palabraUsuario.contains(sintoma.split(" ")[0], ignoreCase = true)) {
                        coincidencias++
                    }
                }
            }

            if (coincidencias > mejorCoincidencia.second) {
                mejorCoincidencia = enfermedad.nombre to coincidencias
                tratamientoSugerido = enfermedad.tratamiento
            }
        }

        val diagnostico = when {
            mejorCoincidencia.second >= 2 -> {
                DiagnosticoResult(
                    enfermedad = mejorCoincidencia.first,
                    confianza = calcularConfianza(mejorCoincidencia.second),
                    tratamiento = tratamientoSugerido,
                    esGrave = esEnfermedadGrave(mejorCoincidencia.first)
                )
            }
            sintomas.contains("mancha") || sintomas.contains("moho") -> {
                DiagnosticoResult(
                    enfermedad = "Posible enfermedad fúngica",
                    confianza = 65,
                    tratamiento = "Aplicar fungicida preventivo. Mejorar ventilación. Reducir humedad excesiva.",
                    esGrave = false
                )
            }
            sintomas.contains("amarill") || sintomas.contains("marchit") -> {
                DiagnosticoResult(
                    enfermedad = "Posible deficiencia nutricional o exceso de agua",
                    confianza = 60,
                    tratamiento = "Verificar riego. Aplicar fertilizante balanceado. Revisar drenaje.",
                    esGrave = false
                )
            }
            sintomas.contains("agujero") || sintomas.contains("insecto") -> {
                DiagnosticoResult(
                    enfermedad = "Ataque de insectos plaga",
                    confianza = 70,
                    tratamiento = "Identificar plaga específica. Aplicar insecticida orgánico o químico según necesidad. Usar trampas.",
                    esGrave = false
                )
            }
            else -> {
                DiagnosticoResult(
                    enfermedad = "No se identificó enfermedad específica",
                    confianza = 30,
                    tratamiento = "Consulte con un agrónomo local para diagnóstico presencial. Tome fotos claras de los síntomas.",
                    esGrave = false
                )
            }
        }

        return diagnostico
    }

    private fun calcularConfianza(coincidencias: Int): Int {
        return when (coincidencias) {
            4 -> 95
            3 -> 85
            2 -> 75
            1 -> 60
            else -> 40
        }.coerceIn(0, 100)
    }

    private fun esEnfermedadGrave(enfermedad: String): Boolean {
        val enfermedadesGraves = listOf("rancha", "phytophthora", "verruga")
        return enfermedadesGraves.any { enfermedad.contains(it, ignoreCase = true) }
    }

    private fun mostrarResultado(resultado: DiagnosticoResult) {
        binding.layoutResultado.visibility = View.VISIBLE
        binding.tvResultado.visibility = View.VISIBLE

        var texto = "🔍 DIAGNÓSTICO IA\n\n"
        texto += "🦠 Enfermedad: ${resultado.enfermedad}\n\n"
        texto += "📊 Confianza: ${resultado.confianza}%\n"

        if (resultado.confianza < 60) {
            texto += "⚠️ Confianza baja - Se recomienda consulta presencial\n"
        }

        texto += "\n💊 TRATAMIENTO SUGERIDO:\n"
        texto += resultado.tratamiento + "\n"

        if (resultado.esGrave) {
            texto += "\n🚨 ATENCIÓN: Enfermedad grave. Actuar inmediatamente.\n"
        }

        texto += "\n📌 Recomendaciones generales:\n"
        texto += "• Aísle plantas afectadas si es posible\n"
        texto += "• Limpie herramientas entre usos\n"
        texto += "• Monitoree diariamente\n"
        texto += "• Documente con fotos\n"

        binding.tvResultado.text = texto
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

data class DiagnosticoResult(
    val enfermedad: String,
    val confianza: Int,
    val tratamiento: String,
    val esGrave: Boolean
)