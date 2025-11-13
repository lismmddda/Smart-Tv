package com.example.myapplication

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Video(
    val title: String,
    val subtitle: String,
    val description: String,
    val video: Int // ID del recurso raw
) : Parcelable
