
package cl.registromedidores.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Entidad que representa una medición registrada
// en la base de datos SQLite.
@Entity(tableName = "mediciones")
data class Medicion(

    // Identificador único generado automáticamente.
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // Tipo de servicio: agua, luz o gas.
    val tipo: String,

    // Valor registrado por el medidor.
    val valor: Double,

    // Fecha de la medición.
    val fecha: String
)
