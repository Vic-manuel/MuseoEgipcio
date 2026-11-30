package com.example.museoegipcio.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.museoegipcio.Dorado
import com.example.museoegipcio.NegroEgipcio
import com.example.museoegipcio.data.DataSource
import com.example.museoegipcio.model.Articulo
import com.example.museoegipcio.components.ListaArticulos


@Composable
fun SeccionScreen(
    titulo: String,
    onVolver: () -> Unit,
    onArticuloClick: (Articulo) -> Unit
) {

    // Seleccionamos los artículos según la sección
    val articulos = when (titulo) {
        "VIDA COTIDIANA" -> DataSource.vidaCotidiana
        "ARQUITECTURA" -> DataSource.arquitectura
        "ARTE" -> DataSource.arte
        else -> emptyList()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NegroEgipcio)
    ) {

        // Encabezado
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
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

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = titulo,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Dorado
            )

            Text(
                text = "Explora nuestros artículos históricos",
                fontSize = 14.sp,
                color = Color.White
            )
        }

        // Lista de artículos
        ListaArticulos(
            articulos = articulos,
            onArticuloClick = onArticuloClick
        )
    }
}