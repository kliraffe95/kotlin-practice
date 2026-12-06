package com.example.a9days.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.a9days.R

data class Day(
    @StringRes val day: Int,
    @DrawableRes val image: Int,
    @StringRes val description: Int
)

val days = listOf(
    Day(R.string.title1, R.drawable.nier, R.string.description1),
    Day(R.string.title1, R.drawable.gurumin, R.string.description2),
    Day(R.string.title1, R.drawable.suikoden, R.string.description3),
    Day(R.string.title1, R.drawable.napple_tale, R.string.description4),
    Day(R.string.title1, R.drawable.astral_chain, R.string.description5),
    Day(R.string.title1, R.drawable.atelier_rorona, R.string.description6),
    Day(R.string.title1, R.drawable.bravely_default, R.string.description7),
    Day(R.string.title1, R.drawable.lost_odyssey, R.string.description8),
    Day(R.string.title1, R.drawable.shadow_hearts, R.string.description9),
)
