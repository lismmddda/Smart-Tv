package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.leanback.app.BrowseSupportFragment
import androidx.leanback.widget.*

class MainFragment : BrowseSupportFragment() {
    override fun onViewCreated(view: android.view.View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Cambiar color del sidebar
        brandColor = resources.getColor(R.color.sidebar_background, null)

        // Crear ListRowPresenter para las filas
        val listRowPresenter = ListRowPresenter().apply {
            setRowHeight(400)
        }

        // Adaptador principal con filas
        val categoriesAdapter = ArrayObjectAdapter(listRowPresenter)

        // Nombres de las 5 categorías
        val categoryNames = listOf("Acción", "Comedia", "Drama", "Aventura", "Infantil")

        // Lista de videos por categoría
        val categoryVideos = listOf(
            listOf(R.raw.corto, R.raw.cortoseis, R.raw.cortosiete, R.raw.corto, R.raw.corto10),
            listOf(R.raw.cortocinco, R.raw.cortosiete, R.raw.cortodos, R.raw.cortoseis, R.raw.cortocinco),
            listOf(R.raw.cortosiete, R.raw.cortodos, R.raw.cortoseis, R.raw.cortocinco, R.raw.corto),
            listOf(R.raw.corto, R.raw.cortocinco, R.raw.corto10, R.raw.corto, R.raw.cortodos),
            listOf(R.raw.corto10, R.raw.cortoseis, R.raw.corto, R.raw.cortodos, R.raw.cortocinco)
        )

        for ((index, category) in categoryNames.withIndex()) {
            val videoAdapter = ArrayObjectAdapter(Card())
            val videos = categoryVideos[index]

            for ((i, videoRes) in videos.withIndex()) {
                videoAdapter.add(
                    Video(
                        title = "$category Video ${i + 1}",
                        subtitle = "Subtítulo ${i + 1}",
                        description = "Descripción del video ${i + 1} de $category",
                        video = videoRes
                    )
                )
            }

            val header = HeaderItem(index.toLong(), category)
            categoriesAdapter.add(ListRow(header, videoAdapter))
        }

        adapter = categoriesAdapter

        onItemViewClickedListener = OnItemViewClickedListener { _, item, _, _ ->
            val intent = Intent(requireContext(), PlayActivity::class.java).apply {
                putExtra(PlayActivity.MOVIE_EXTRA, item as Video)
            }
            startActivity(intent)
        }
    }
}
