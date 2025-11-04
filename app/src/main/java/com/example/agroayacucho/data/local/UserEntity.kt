package com.example.agroayacucho.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val email: String,
    val password: String,
    val telefono: String? = null,
    val fechaRegistro: Long = System.currentTimeMillis()
)