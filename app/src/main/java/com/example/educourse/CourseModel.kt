package com.example.educourse

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class CourseModel(
    val title: String,
    val category: String,
    val rating: Double,
    val description: String,
    val imageRes: Int // Kita pakai ID gambar (Integer)
) : Parcelable