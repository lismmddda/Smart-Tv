package com.example.myapplication

import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import android.widget.MediaController
import android.widget.TextView
import android.widget.VideoView
import androidx.fragment.app.FragmentActivity

class PlayActivity : FragmentActivity() {
    companion object {
        const val MOVIE_EXTRA = "extra:movie"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_play)

        val videoView = findViewById<VideoView>(R.id.videoView)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)
        val btnBack = findViewById<ImageButton>(R.id.btn_back)

        // Configurar botón de regresar
        btnBack.setOnClickListener { finish() }

        val video: Video? = intent.getParcelableExtra(MOVIE_EXTRA)
        if (video != null) {
            // Mostrar descripción
            tvDescription.text = video.description

            // Configurar y reproducir video
            val uri = Uri.parse("android.resource://$packageName/${video.video}")
            val controller = MediaController(this)
            controller.setAnchorView(videoView)
            videoView.setMediaController(controller)
            videoView.setVideoURI(uri)
            videoView.requestFocus()
            videoView.start()
        }
    }
}
