
package cl.registromedidores.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Configuración de la base de datos SQLite.
@Database(
    entities = [Medicion::class],
    version = 1,
    exportSchema = false
)
abstract class MedicionDatabase : RoomDatabase() {

    // Acceso a las operaciones de la base de datos.
    abstract fun medicionDao(): MedicionDao

    companion object {

        @Volatile
        private var INSTANCE: MedicionDatabase? = null

        // Obtiene o crea una instancia de la base de datos.
        fun obtenerBaseDatos(context: Context): MedicionDatabase {

            return INSTANCE ?: synchronized(this) {

                val instancia = Room.databaseBuilder(
                    context.applicationContext,
                    MedicionDatabase::class.java,
                    "registro_medidores.db"
                ).build()

                INSTANCE = instancia
                instancia
            }
        }
    }
}
