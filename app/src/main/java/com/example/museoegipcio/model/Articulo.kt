package com.example.museoegipcio.model

data class Articulo(

    val id: Int,
    val titulo: String,
    val descripcion: String,
    val detalle: String,
    val imagen: Int,
    val descripcionAudio: String,
    val imagenSecundaria: Int = 0,
    val descripcionAudioSecundaria: String
)