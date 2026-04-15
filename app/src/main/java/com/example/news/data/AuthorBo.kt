package com.example.news.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class AuthorBo(
    val name: String,
    val lastName: String,
    val avatarResId: Int
) : Parcelable