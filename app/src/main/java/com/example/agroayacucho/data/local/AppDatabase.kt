package com.example.agroayacucho.data.local

import android.content.Context
import androidx.room.*

@Entity(tableName = "mis_cultivos")
data class MiCultivoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val fechaSiembra: String,
    val area: String,
    val ubicacion: String,
    val notas: String
)

@Dao
interface CultivosDao {
    @Query("SELECT * FROM mis_cultivos")
    suspend fun getTodos(): List<MiCultivoEntity>

    @Insert
    suspend fun insertar(cultivo: MiCultivoEntity)

    @Delete
    suspend fun eliminar(cultivo: MiCultivoEntity)
}

@Database(entities = [MiCultivoEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun cultivosDao(): CultivosDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "agro_ayacucho_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}