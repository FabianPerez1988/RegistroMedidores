package cl.registromedidores.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import cl.registromedidores.app.navigation.AppNavigation
import cl.registromedidores.app.ui.theme.RegistroMedidoresTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RegistroMedidoresTheme {
                AppNavigation()
            }
        }
    }
}