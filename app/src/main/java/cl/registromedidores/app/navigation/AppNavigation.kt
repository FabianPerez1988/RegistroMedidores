
package cl.registromedidores.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import cl.registromedidores.app.ui.screens.FormularioScreen
import cl.registromedidores.app.ui.screens.ListadoScreen
import cl.registromedidores.app.viewmodel.MedicionViewModel

@Composable
fun AppNavigation(
    medicionViewModel: MedicionViewModel = viewModel()
) {
    val navController = rememberNavController()

    val mediciones by medicionViewModel.mediciones
        .collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = "listado"
    ) {
        composable("listado") {
            ListadoScreen(
                mediciones = mediciones,
                onNuevaMedicion = {
                    navController.navigate("formulario")
                },
                onEliminarMedicion = { medicion ->
                    medicionViewModel.eliminarMedicion(medicion)
                }
            )
        }

        composable("formulario") {
            FormularioScreen(
                onGuardar = { tipo, valor, fecha ->
                    medicionViewModel.guardarMedicion(
                        tipo, valor, fecha
                    )
                    navController.popBackStack()
                },
                onVolver = {
                    navController.popBackStack()
                }
            )
        }
    }
}
