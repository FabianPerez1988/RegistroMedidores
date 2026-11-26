package cl.registromedidores.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import cl.registromedidores.app.R
import java.time.LocalDate

@Composable
fun FormularioScreen(
    onGuardar: (String, Double, String) -> Unit,
    onVolver: () -> Unit
) {
    var tipo by remember { mutableStateOf("agua") }
    var valor by remember { mutableStateOf("") }
    var fecha by remember {
        mutableStateOf(LocalDate.now().toString())
    }
    var error by remember { mutableStateOf("") }

    val camposObligatorios =
        stringResource(R.string.campos_obligatorios)

    val valorInvalido =
        stringResource(R.string.valor_invalido)

    val fechaInvalida =
        stringResource(R.string.fecha_invalida)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.titulo_formulario))
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Seleccion del tipo de servicio
            Text(
                text = stringResource(R.string.tipo_servicio),
                style = MaterialTheme.typography.titleMedium
            )

            Row {
                RadioButton(
                    selected = tipo == "agua",
                    onClick = { tipo = "agua" }
                )
                Text(
                    text = stringResource(R.string.agua),
                    modifier = Modifier.padding(top = 14.dp)
                )
            }

            Row {
                RadioButton(
                    selected = tipo == "luz",
                    onClick = { tipo = "luz" }
                )
                Text(
                    text = stringResource(R.string.luz),
                    modifier = Modifier.padding(top = 14.dp)
                )
            }

            Row {
                RadioButton(
                    selected = tipo == "gas",
                    onClick = { tipo = "gas" }
                )
                Text(
                    text = stringResource(R.string.gas),
                    modifier = Modifier.padding(top = 14.dp)
                )
            }

            // Valor del medidor
            OutlinedTextField(
                value = valor,
                onValueChange = {
                    valor = it
                    error = ""
                },
                label = {
                    Text(stringResource(R.string.valor_medidor))
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal
                ),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Fecha de la medicion
            OutlinedTextField(
                value = fecha,
                onValueChange = {
                    fecha = it
                    error = ""
                },
                label = {
                    Text(stringResource(R.string.fecha))
                },
                placeholder = {
                    Text("AAAA-MM-DD")
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Mensaje de validacion
            if (error.isNotEmpty()) {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error
                )
            }

            // Boton guardar
            Button(
                onClick = {
                    val valorNumerico =
                        valor.replace(',', '.').toDoubleOrNull()

                    val fechaValida = runCatching {
                        LocalDate.parse(fecha)
                    }.isSuccess

                    when {
                        valor.isBlank() || fecha.isBlank() -> {
                            error = camposObligatorios
                        }

                        valorNumerico == null ||
                                !valorNumerico.isFinite() ||
                                valorNumerico < 0 -> {
                            error = valorInvalido
                        }

                        !fechaValida -> {
                            error = fechaInvalida
                        }

                        else -> {
                            error = ""
                            onGuardar(tipo, valorNumerico, fecha)
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.guardar))
            }

            // Boton cancelar
            OutlinedButton(
                onClick = onVolver,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.cancelar))
            }
        }
    }
}
