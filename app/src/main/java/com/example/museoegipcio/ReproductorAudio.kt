package com.example.museoegipcio

import android.content.Context
import android.media.MediaPlayer


class ReproductorAudio(private val context: Context) {
    private var reproductor: MediaPlayer? = null



    fun reproducir(audio: Int){
        detener()

        reproductor = MediaPlayer.create(
            context,
            R.raw.ambiente_nilo
        )

        reproductor?.isLooping = true
        reproductor?.start()
    }


    fun detener(){
        reproductor?.stop()
        reproductor?.release()
        reproductor = null
    }
}