
package com.example.museoegipcio


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.museoegipcio.ui.theme.MuseoEgipcioTheme
import androidx.compose.runtime.*
import androidx.compose.foundation.clickable
import com.example.museoegipcio.model.Articulo
import com.example.museoegipcio.screens.SeccionScreen
import com.example.museoegipcio.screens.PantallaDetalleArticulo
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.example.museoegipcio.data.DataSource
import com.example.museoegipcio.screens.VideosScreen


val Dorado = Color(0xFFD4AF37)
val AzulEgipcio = Color(0xFF123B50)
val Arena = Color(0xFFF4E4C1)
val NegroEgipcio = Color(0xFF171717)


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MuseoEgipcioTheme {
                PantallaInicio()
            }
        }
    }
}

@Composable
fun PantallaInicio() {

    var mostrarMenu by remember { mutableStateOf(false) }

    if (mostrarMenu) {
        PantallaMenu()
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NegroEgipcio)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "𓂀",
            fontSize = 80.sp,
            color = Dorado
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "MUSEO INTERACTIVO",
            fontSize = 18.sp,
            color = Dorado,
            fontWeight = FontWeight.Bold,
            letterSpacing = 3.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "DEL ANTIGUO EGIPTO",
            fontSize = 27.sp,
            color = Arena,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Descubre los secretos de una de las civilizaciones más fascinantes de la historia.",
            fontSize = 16.sp,
            color = Color.White,
            textAlign = TextAlign.Center,
            lineHeight = 24.sp
        )

        Spacer(modifier = Modifier.height(35.dp))

        Button(
            onClick = { mostrarMenu = true },
            colors = ButtonDefaults.buttonColors(
                containerColor = Dorado,
                contentColor = NegroEgipcio
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {
            Text(
                text = "EXPLORAR EL MUSEO",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}




@Composable
fun PantallaMenu() {

    var seccionSeleccionada by remember {
        mutableStateOf<String?>(null)
    }

    var articuloSeleccionado by remember {
        mutableStateOf<Articulo?>(null)
    }

    var articulosActuales by remember {
        mutableStateOf<List<Articulo>>(emptyList())
    }

    var mostrarVideos by remember { mutableStateOf(false) }

    if (mostrarVideos) {
        VideosScreen(
            onVolver = {
                mostrarVideos = false
            }
        )
        return
    }


    if (articuloSeleccionado != null) {
        PantallaDetalleArticulo(
            articulo = articuloSeleccionado!!,
            articulos = articulosActuales,
            onVolver = { articuloSeleccionado = null },
            onCambiarArticulo = { nuevoArticulo ->
                articuloSeleccionado = nuevoArticulo
            }
        )
        return
    }


    if (seccionSeleccionada != null) {

        articulosActuales = when (seccionSeleccionada) {
            "VIDA COTIDIANA" -> DataSource.vidaCotidiana
            "ARQUITECTURA" -> DataSource.arquitectura
            "ARTE" -> DataSource.arte
            else -> emptyList()
        }

        SeccionScreen(
            titulo = seccionSeleccionada!!,
            onVolver = { seccionSeleccionada = null },
            onArticuloClick = { articulo ->
                articuloSeleccionado = articulo
            }
        )
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NegroEgipcio)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(35.dp))

        Text(
            text = "𓂀",
            fontSize = 55.sp,
            color = Dorado
        )

        Text(
            text = "EXPLORA EL ANTIGUO EGIPTO",
            fontSize = 21.sp,
            color = Arena,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(30.dp))

        TarjetaSeccion(
            titulo = "VIDA COTIDIANA",
            descripcion = "Conoce cómo vivían los antiguos egipcios.",
            onClick = { seccionSeleccionada = "VIDA COTIDIANA" }
        )

        Spacer(modifier = Modifier.height(16.dp))

        TarjetaSeccion(
            titulo = "ARQUITECTURA",
            descripcion = "Descubre pirámides, templos y monumentos.",
            onClick = { seccionSeleccionada = "ARQUITECTURA" }
        )

        Spacer(modifier = Modifier.height(16.dp))

        TarjetaSeccion(
            titulo = "ARTE",
            descripcion = "Explora pinturas, esculturas y jeroglíficos.",
            onClick = { seccionSeleccionada = "ARTE" }
        )

        Button(
            onClick = {
                mostrarVideos = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .semantics {
                    contentDescription = "Abrir la sección de documentales sobre el Antiguo Egipto"
                }
        ) {
            Text("Ver documentales")
        }
    }


}

@Composable
fun TarjetaSeccion(
    titulo: String,
    descripcion: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp)
            .clickable { onClick() }
            .semantics {
                contentDescription = "$titulo. $descripcion. Tocar dos veces para abrir esta sección."
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = AzulEgipcio
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = titulo,
                fontSize = 19.sp,
                color = Dorado,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = descripcion,
                fontSize = 14.sp,
                color = Color.White
            )
        }
    }
}



@Composable
fun PantallaContenidoSeccion(
    titulo: String,
    onVolver: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NegroEgipcio)
            .padding(20.dp)
    ) {

        Button(
            onClick = onVolver,
            colors = ButtonDefaults.buttonColors(
                containerColor = Dorado,
                contentColor = NegroEgipcio
            )
        ) {
            Text("← Volver al menú")
        }

        Spacer(modifier = Modifier.height(35.dp))

        Text(
            text = titulo,
            fontSize = 27.sp,
            color = Dorado,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Bienvenido a la sección $titulo del Museo Interactivo de Arte del Antiguo Egipto.",
            fontSize = 17.sp,
            color = Arena,
            lineHeight = 26.sp
        )
    }
}







