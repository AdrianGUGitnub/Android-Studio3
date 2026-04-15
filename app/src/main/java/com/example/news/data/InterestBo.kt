package com.example.news.data


import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class InterestBo(
    val id: Int,
    val name: String,var isSelected: Boolean = false
) : Parcelable