package cl.registromedidores.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import cl.registromedidores.app.R
import cl.registromedidores.app.data.Medicion

@Composable
fun ListadoScreen(
    mediciones: List<Medicion>,
    onNuevaMedicion: () -> Unit,
    onEliminarMedicion: (Medicion) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.titulo_listado))
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onNuevaMedicion,
                text = {
                    Text(stringResource(R.string.nueva_medicion))
                },
                icon = {
                    Text("+")
                }
            )
        }
    ) { padding ->

        if (mediciones.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(stringResource(R.string.sin_mediciones))
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 16.dp,
                    bottom = 88.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(mediciones, key = { it.id }) { medicion ->
                    TarjetaMedicion(
                        medicion = medicion,
                        onEliminar = {
                            onEliminarMedicion(medicion)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TarjetaMedicion(
    medicion: Medicion,
    onEliminar: () -> Unit
) {
    var mostrarConfirmacion by remember {
        mutableStateOf(false)
    }

    val icono = when (medicion.tipo.lowercase()) {
        "agua" -> R.drawable.ic_agua
        "luz" -> R.drawable.ic_luz
        "gas" -> R.drawable.ic_gas
        else -> R.drawable.ic_agua
    }

    val nombreServicio = when (medicion.tipo.lowercase()) {
        "agua" -> stringResource(R.string.agua)
        "luz" -> stringResource(R.string.luz)
        "gas" -> stringResource(R.string.gas)
        else -> medicion.tipo
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(icono),
                contentDescription = nombreServicio,
                modifier = Modifier.size(48.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = nombreServicio,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "${stringResource(R.string.valor_medidor)}: ${medicion.valor}"
                )

                Text(
                    text = "${stringResource(R.string.fecha)}: ${medicion.fecha}"
                )

                TextButton(
                    onClick = {
                        mostrarConfirmacion = true
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text(stringResource(R.string.eliminar))
                }
            }
        }
    }

    // Ventana de confirmacion de eliminacion.
    if (mostrarConfirmacion) {
        AlertDialog(
            onDismissRequest = {
                mostrarConfirmacion = false
            },
            title = {
                Text(
                    stringResource(R.string.confirmar_eliminacion)
                )
            },
            text = {
                Text(
                    stringResource(R.string.mensaje_eliminar)
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        mostrarConfirmacion = false
                        onEliminar()
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text(stringResource(R.string.eliminar))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        mostrarConfirmacion = false
                    }
                ) {
                    Text(stringResource(R.string.cancelar))
                }
            }
        )
    }
}
