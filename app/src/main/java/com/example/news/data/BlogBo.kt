package com.example.news.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class BlogBo(
    val description: String,
    val body: String
) : Parcelable