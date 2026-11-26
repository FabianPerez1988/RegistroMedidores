package cl.registromedidores.app.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// Interfaz para acceder a la base de datos.
@Dao
interface MedicionDao {

    // Guarda una nueva medición.
    @Insert
    suspend fun insertarMedicion(medicion: Medicion)

    // Obtiene las mediciones ordenadas por fecha.
    @Query("SELECT * FROM mediciones ORDER BY fecha DESC, id DESC")
    fun obtenerMediciones(): Flow<List<Medicion>>

    // Elimina una medición seleccionada.
    @Delete
    suspend fun eliminarMedicion(medicion: Medicion)
}