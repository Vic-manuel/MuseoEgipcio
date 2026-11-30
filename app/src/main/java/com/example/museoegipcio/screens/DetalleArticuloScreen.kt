package com.example.museoegipcio.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.museoegipcio.Dorado
import com.example.museoegipcio.AzulEgipcio
import com.example.museoegipcio.NegroEgipcio
import com.example.museoegipcio.model.Articulo
import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.getValue
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.museoegipcio.R
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import kotlin.math.roundToInt
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics


@Composable
fun PantallaDetalleArticulo(
    articulo: Articulo,
    articulos: List<Articulo>,
    onVolver: () -> Unit,
    onCambiarArticulo: (Articulo) -> Unit
) {

    val indiceActual = articulos.indexOfFirst {
        it.id == articulo.id
    }

    var escalaImagen by remember(articulo.id) {
        mutableFloatStateOf(1f)
    }

    var escalaImagenSecundaria by remember(articulo.id) {
        mutableFloatStateOf(1f)
    }

    var desplazamientoImagen by remember(articulo.id) {
        mutableStateOf(Offset.Zero)
    }

    var tamanoTexto by remember {
        mutableFloatStateOf(17f)
    }

    var altoContraste by remember {
        mutableStateOf(false)
    }

    var desplazamientoImagenSecundaria by remember(articulo.id) {
        mutableStateOf(Offset.Zero)
    }



    fun restablecerVista() {
        tamanoTexto = 17f
        altoContraste = false

        escalaImagen = 1f
        desplazamientoImagen = Offset.Zero

        escalaImagenSecundaria = 1f
        desplazamientoImagenSecundaria = Offset.Zero
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                if (altoContraste) {
                    Color.Black
                } else {
                    NegroEgipcio
                }
            )
            .pointerInput(articulo.id) {
                var desplazamientoHorizontal = 0f

                detectHorizontalDragGestures(
                    onHorizontalDrag = { _, cantidad ->
                        desplazamientoHorizontal += cantidad
                    },
                    onDragEnd = {
                        if (desplazamientoHorizontal < -100f &&
                            indiceActual < articulos.lastIndex
                        ) {
                            onCambiarArticulo(articulos[indiceActual + 1])
                        } else if (
                            desplazamientoHorizontal > 100f &&
                            indiceActual > 0
                        ) {
                            onCambiarArticulo(articulos[indiceActual - 1])
                        }

                        desplazamientoHorizontal = 0f
                    }
                )
            }
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Button(
            onClick = onVolver,
            modifier = Modifier.semantics {
                contentDescription = "Volver a la lista de artículos"
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Dorado,
                contentColor = NegroEgipcio
            )
        ) {
            Text("← Volver a los artículos")
        }




        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Button(
                onClick = {
                    if (indiceActual > 0) {
                        onCambiarArticulo(articulos[indiceActual - 1])
                    }
                },
                modifier = Modifier.semantics {
                    contentDescription = "Mostrar artículo anterior"
                },
                enabled = indiceActual > 0
            ) {
                Text("← Anterior")
            }

            Button(
                onClick = {
                    if (indiceActual < articulos.lastIndex) {
                        onCambiarArticulo(articulos[indiceActual + 1])
                    }
                },
                modifier = Modifier.semantics {
                    contentDescription = "Mostrar artículo siguiente"
                },
                enabled = indiceActual >= 0 &&
                        indiceActual < articulos.lastIndex
            ) {
                Text("Siguiente →")
            }
        }

        Spacer(modifier = Modifier.height(25.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Button(
                onClick = {
                    tamanoTexto = (tamanoTexto - 1f).coerceAtLeast(12f)
                },
                modifier = Modifier.semantics {
                    contentDescription = "Disminuir tamaño del texto"
                }
            ) {
                Text("A-")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    tamanoTexto = (tamanoTexto + 1f).coerceAtMost(28f)
                },
                modifier = Modifier.semantics {
                    contentDescription = "Aumentar tamaño del texto"
                }
            ) {
                Text("A+")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    altoContraste = !altoContraste
                },
                modifier = Modifier.semantics {
                    contentDescription = "Activar o desactivar alto contraste"
                }
            ) {
                Text("Contraste")
            }


            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    restablecerVista()
                },
                modifier = Modifier.semantics {
                    contentDescription = "Restablecer tamaño del texto, contraste y zoom de las imágenes"
                }
            ) {
                Text("Restablecer")
            }


        }

        Text(
            text = articulo.titulo,
            fontSize = (tamanoTexto + 10f).sp,
            fontWeight = FontWeight.Bold,
            color = if (altoContraste) Color.Yellow else Dorado,
            lineHeight = ((tamanoTexto + 10f) * 1.25f).sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (articulo.imagen != 0) {
            Image(
                painter = painterResource(id = articulo.imagen),
                contentDescription = articulo.descripcionAudio,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .graphicsLayer {
                        scaleX = escalaImagen
                        scaleY = escalaImagen
                        translationX = desplazamientoImagen.x
                        translationY = desplazamientoImagen.y
                    }
                    .pointerInput(articulo.id) {
                        detectTransformGestures { _, desplazamiento, zoom, _ ->

                            escalaImagen = (escalaImagen * zoom)
                                .coerceIn(1f, 3f)

                            desplazamientoImagen =
                                if (escalaImagen > 1f) {
                                    desplazamientoImagen + desplazamiento
                                } else {
                                    Offset.Zero
                                }
                        }
                    },
                contentScale = ContentScale.Crop
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = {
                        escalaImagen = (escalaImagen - 0.25f)
                            .coerceAtLeast(1f)

                        if (escalaImagen == 1f) {
                            desplazamientoImagen = Offset.Zero
                        }
                    }
                ) {
                    Text("Alejar -")
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        escalaImagen = (escalaImagen + 0.25f)
                            .coerceAtMost(3f)
                    }
                ) {
                    Text("Ampliar +")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        if (articulo.imagenSecundaria != 0) {
            Image(
                painter = painterResource(id = articulo.imagenSecundaria),
                contentDescription = articulo.descripcionAudioSecundaria,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = {
                        escalaImagenSecundaria =
                            (escalaImagenSecundaria - 0.25f).coerceAtLeast(1f)

                        if (escalaImagenSecundaria == 1f) {
                            desplazamientoImagenSecundaria = Offset.Zero
                        }
                    },
                    modifier = Modifier.semantics {
                        contentDescription = "Alejar imagen secundaria"
                    }
                ) {
                    Text("Alejar -")
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        escalaImagenSecundaria =
                            (escalaImagenSecundaria + 0.25f).coerceAtMost(3f)
                    },
                    modifier = Modifier.semantics {
                        contentDescription = "Ampliar imagen secundaria"
                    }
                ) {
                    Text("Ampliar +")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            ControlAudio(
                audio = when (articulo.id) {
                    1 -> R.raw.ambiente_mercado
                    2 -> R.raw.ambiente_tejido
                    4 -> R.raw.ambiente_oficios
                    5 -> R.raw.ambiente_escribas
                    7 -> R.raw.ambiente_templo
                    8 -> R.raw.ambiente_tumba
                    9 -> R.raw.ambiente_obeliscos
                    10 -> R.raw.ambiente_construccion
                    12 -> R.raw.ambiente_escultura
                    13 -> R.raw.ambiente_jeroglificos
                    14 -> R.raw.ambiente_joyeria
                    15 -> R.raw.ambiente_funerario
                    in 6..10 -> R.raw.ambiente_cantera
                    in 11..15 -> R.raw.ambiente_arte
                    else -> R.raw.ambiente_nilo
                },
                tituloAudio = when (articulo.id) {
                    1 -> "Ambiente de mercado egipcio"
                    2 -> "Ambiente de tejido y elaboración de prendas"
                    4 -> "Ambiente de talleres y oficios"
                    5 -> "Ambiente de escribas egipcios"
                    7 -> "Ambiente ceremonial de un templo egipcio"
                    8 -> "Ambiente de una tumba egipcia"
                    9 -> "Ambiente de tallado de obeliscos"
                    10 -> "Ambiente de construcción egipcia"
                    12 -> "Ambiente de escultores egipcios"
                    13 -> "Ambiente de grabado de jeroglíficos"
                    14 -> "Ambiente de orfebres egipcios"
                    15 -> "Ambiente de ceremonia funeraria egipcia"
                    in 6..10 -> "Sonido ambiental de construcción"
                    in 11..15 -> "Ambiente de arte egipcio"
                    else -> "Sonido ambiental del río Nilo"
                }
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = if (altoContraste) {
                    Color.Black
                } else {
                    AzulEgipcio
                }
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 5.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = "RESUMEN",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Dorado
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = articulo.descripcion,
                    fontSize = tamanoTexto.sp,
                    color = if (altoContraste) Color.Yellow else Color.White,
                    lineHeight = (tamanoTexto * 1.6f).sp
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "CONOCE MÁS",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Dorado
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = articulo.detalle,
            fontSize = tamanoTexto.sp,
            color = if (altoContraste) Color.Yellow else Color.White,
            lineHeight = (tamanoTexto * 1.6f).sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = if (altoContraste) {
                    Color.Black
                } else {
                    AzulEgipcio
                }
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "DESCRIPCIÓN DE LA IMAGEN",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Dorado
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = articulo.descripcionAudio,
                    fontSize = 14.sp,
                    color = Color.White,
                    lineHeight = 22.sp
                )
            }
        }
    }
}



@Composable
fun ControlAudio(audio: Int, tituloAudio: String) {
    val context = androidx.compose.ui.platform.LocalContext.current

    val reproductor = remember {
        com.example.museoegipcio.ReproductorAudio(context)
    }

    var reproduciendo by remember {
        androidx.compose.runtime.mutableStateOf(false)
    }

    Column {
        Text(
            text = tituloAudio,
            color = Dorado,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                if (reproduciendo) {
                    reproductor.detener()
                } else {
                    reproductor.reproducir(audio)
                }

                reproduciendo = !reproduciendo
            }
        ) {
            Text(
                text = if (reproduciendo) {
                    "Detener audio"
                } else {
                    "Reproducir audio"
                }
            )
        }
    }

    androidx.compose.runtime.DisposableEffect(Unit) {
        onDispose {
            reproductor.detener()
        }
    }
}
