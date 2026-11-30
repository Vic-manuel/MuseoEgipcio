package com.example.museoegipcio.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.museoegipcio.model.Articulo
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource



@Composable
fun TarjetaArticulo(
    articulo: Articulo,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = AzulEgipcio
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Image(
                painter = painterResource(id = articulo.imagen),
                contentDescription = articulo.descripcionAudio,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = articulo.titulo,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Dorado
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = articulo.descripcion,
                fontSize = 14.sp,
                color = Color.White,
                lineHeight = 21.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "TOCAR PARA EXPLORAR →",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Dorado
            )
        }
    }
}