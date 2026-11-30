package com.example.museoegipcio.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.museoegipcio.ReproductorYouTube

@Composable
fun VideosScreen(
    onVolver: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = "Documentales del Antiguo Egipto",
            fontSize = 24.sp,
            modifier = Modifier.semantics {
                contentDescription = "Sección de documentales del Antiguo Egipto"
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Documental 1: El Antiguo Egipto",
            fontSize = 18.sp,
            modifier = Modifier.semantics {
                contentDescription = "Primer documental: El Antiguo Egipto"
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        ReproductorYouTube(
            videoId = "FG08GoU-zic",
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
        )


        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Documental 2: Historia del Antiguo Egipto",
            fontSize = 18.sp,
            modifier = Modifier.semantics {
                contentDescription = "Segundo documental: Historia del Antiguo Egipto"
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        ReproductorYouTube(
            videoId = "OYh_c2dzbnk",
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
        )


        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Documental 3: Misterios del Antiguo Egipto",
            fontSize = 18.sp,
            modifier = Modifier.semantics {
                contentDescription = "Tercer documental: Misterios del Antiguo Egipto"
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        ReproductorYouTube(
            videoId = "tHVML-98b1k",
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
        )



        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Documental 4: Cultura y Civilización Egipcia",
            fontSize = 18.sp,
            modifier = Modifier.semantics {
                contentDescription = "Cuarto documental: Cultura y Civilización Egipcia"
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        ReproductorYouTube(
            videoId = "D92KAgURZNg",
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Documental 5: El Legado del Antiguo Egipto",
            fontSize = 18.sp,
            modifier = Modifier.semantics {
                contentDescription = "Quinto documental: El Legado del Antiguo Egipto"
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        ReproductorYouTube(
            videoId = "H7zrNkbGP4Q",
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onVolver,
            modifier = Modifier.semantics {
                contentDescription = "Regresar al menú principal del museo"
            }
        ) {
            Text("Regresar")
        }
    }
}