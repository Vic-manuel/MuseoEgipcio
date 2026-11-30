package com.example.museoegipcio

import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.viewinterop.AndroidView

@Composable
fun ReproductorYouTube(
    videoId: String,
    modifier: Modifier = Modifier
) {
    AndroidView(
        modifier = modifier.semantics {
            contentDescription = "Reproductor de video de YouTube. Utiliza los controles del reproductor para reproducir, pausar y ajustar el video."
        },
        factory = { context ->

            WebView(context).apply {

                settings.javaScriptEnabled = true
                settings.domStorageEnabled = true
                settings.mediaPlaybackRequiresUserGesture = true

                webViewClient = WebViewClient()
                webChromeClient = WebChromeClient()

                val encabezados = mapOf(
                    "Referer" to "https://${context.packageName}/"
                )

                val url =
                    "https://www.youtube.com/embed/$videoId"

                loadUrl(url, encabezados)
            }
        }
    )
}