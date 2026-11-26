package cl.registromedidores.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import cl.registromedidores.app.data.Medicion
import cl.registromedidores.app.data.MedicionDatabase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// ViewModel encargado de gestionar las mediciones.
class MedicionViewModel(application: Application) :
    AndroidViewModel(application) {

    // Obtiene el acceso a la base de datos.
    private val dao = MedicionDatabase
        .obtenerBaseDatos(application)
        .medicionDao()

    // Mantiene actualizado el listado de mediciones.
    val mediciones: StateFlow<List<Medicion>> =
        dao.obtenerMediciones().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Registra una nueva medición.
    fun guardarMedicion(
        tipo: String,
        valor: Double,
        fecha: String
    ) {
        viewModelScope.launch {

            val medicion = Medicion(
                tipo = tipo,
                valor = valor,
                fecha = fecha
            )

            dao.insertarMedicion(medicion)
        }
    }

    // Elimina una medición de la base de datos.
    fun eliminarMedicion(medicion: Medicion) {
        viewModelScope.launch {
            dao.eliminarMedicion(medicion)
        }
    }
}
