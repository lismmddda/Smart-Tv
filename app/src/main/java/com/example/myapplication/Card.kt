package com.example.myapplication

import android.util.DisplayMetrics
import android.view.ViewGroup
import androidx.leanback.widget.ImageCardView
import androidx.leanback.widget.Presenter

class Card : Presenter() {
    override fun onCreateViewHolder(parent: ViewGroup): ViewHolder {
        val card = ImageCardView(parent.context)

        // Hacer responsive según el tamaño de pantalla
        val displayMetrics: DisplayMetrics = parent.context.resources.displayMetrics
        val width = (displayMetrics.widthPixels * 0.3).toInt()   // 30% del ancho
        val height = (width * 9) / 16                             // Mantener relación 16:9
        card.setMainImageDimensions(width, height)

        // Fijar tamaño total incluyendo título
        card.layoutParams = ViewGroup.LayoutParams(width, height + 60)

        card.isFocusable = true
        card.isFocusableInTouchMode = true
        return ViewHolder(card)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, item: Any?) {
        val video = item as Video
        with(viewHolder.view as ImageCardView) {
            titleText = video.title
            contentText = video.subtitle
            mainImage = null // sin imagen de momento
        }
    }

    override fun onUnbindViewHolder(viewHolder: ViewHolder) {
        // Limpieza si se necesitara
    }
}
