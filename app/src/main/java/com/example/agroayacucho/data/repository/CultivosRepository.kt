package com.example.agroayacucho.data.repository

import com.example.agroayacucho.data.models.*

object CultivosRepository {

    fun obtenerCultivosAyacucho(): List<Cultivo> {
        return listOf(
            Cultivo(
                id = 1,
                nombre = "Papa",
                nombreQuechua = "Papa",
                alturaOptima = "2,800 - 4,000 msnm",
                epoca = "Octubre - Diciembre",
                duracion = "5-6 meses",
                descripcion = "Cultivo principal de Ayacucho. Requiere clima frío y suelos bien drenados.",
                enfermedadesComunes = listOf("Rancha", "Gusano blanco", "Verruga"),
                consejos = listOf(
                    "Rotar cultivos cada año",
                    "Usar semilla certificada",
                    "Aplicar abono orgánico antes de siembra"
                )
            ),
            Cultivo(
                id = 2,
                nombre = "Maíz",
                nombreQuechua = "Sara",
                alturaOptima = "2,000 - 3,500 msnm",
                epoca = "Septiembre - Noviembre",
                duracion = "6-7 meses",
                descripcion = "Maíz amiláceo adaptado a zonas altas.",
                enfermedadesComunes = listOf("Mazorquero", "Chupadera", "Roya"),
                consejos = listOf(
                    "Sembrar con primeras lluvias",
                    "Distancia: 80cm entre surcos",
                    "Aporque a los 45 días"
                )
            ),
            Cultivo(
                id = 3,
                nombre = "Quinua",
                nombreQuechua = "Kinuwa",
                alturaOptima = "2,500 - 4,000 msnm",
                epoca = "Agosto - Octubre",
                duracion = "5-6 meses",
                descripcion = "Grano andino de alto valor nutritivo.",
                enfermedadesComunes = listOf("Mildiu", "Kona kona"),
                consejos = listOf(
                    "Requiere poca agua",
                    "Cosechar cuando grano resiste uña",
                    "Secar bien antes de almacenar"
                )
            ),
            Cultivo(
                id = 4,
                nombre = "Habas",
                nombreQuechua = "Hawas",
                alturaOptima = "2,000 - 3,800 msnm",
                epoca = "Octubre - Diciembre",
                duracion = "5-6 meses",
                descripcion = "Leguminosa que mejora el suelo.",
                enfermedadesComunes = listOf("Roya", "Podredumbre raíz"),
                consejos = listOf(
                    "Asociar con maíz o papa",
                    "Aporque ligero",
                    "Cosechar en estado lechoso"
                )
            ),
            Cultivo(
                id = 5,
                nombre = "Tuna",
                nombreQuechua = "Kinuwa",
                alturaOptima = "2,200 - 3,500 msnm",
                epoca = "Todo el año",
                duracion = "12-18 meses",
                descripcion = "Cactácea frutal resistente a sequía.",
                enfermedadesComunes = listOf("Cochinilla", "Pudrición penca"),
                consejos = listOf(
                    "Plantar en terrenos pedregosos",
                    "Poca agua necesaria",
                    "Cosechar frutos maduros temprano"
                )
            )
        )
    }

    fun obtenerEnfermedadesComunes(): List<Enfermedad> {
        return listOf(
            Enfermedad(
                nombre = "Rancha",
                cultivo = "Papa",
                sintomas = listOf("Manchas marrones", "Moho blanco", "Pudrición"),
                tratamiento = "Aplicar fungicida cúprico."
            ),
            Enfermedad(
                nombre = "Gusano blanco",
                cultivo = "Papa",
                sintomas = listOf("Plantas marchitas", "Corte tallo", "Larvas"),
                tratamiento = "Insecticida granulado al suelo."
            ),
            Enfermedad(
                nombre = "Mildiu",
                cultivo = "Quinua",
                sintomas = listOf("Manchas amarillas", "Moho gris", "Granos deformados"),
                tratamiento = "Variedades resistentes. Fungicida preventivo."
            )
        )
    }
}