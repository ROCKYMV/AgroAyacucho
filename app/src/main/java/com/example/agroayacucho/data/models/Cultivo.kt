package com.example.agroayacucho.data.models

data class Cultivo(
    val id: Int,
    val nombre: String,
    val nombreQuechua: String,
    val alturaOptima: String,
    val epoca: String,
    val duracion: String,
    val descripcion: String,
    val enfermedadesComunes: List<String>,
    val consejos: List<String>
)

data class MiCultivo(
    val id: Int = 0,
    val nombre: String,
    val fechaSiembra: String,
    val area: String,
    val ubicacion: String,
    val notas: String = ""
)

data class Enfermedad(
    val nombre: String,
    val cultivo: String,
    val sintomas: List<String>,
    val tratamiento: String
)