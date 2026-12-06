package com.example.a9days.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Day(
    @StringRes val day: Int,
    @DrawableRes val image: Int,
    @StringRes val description: Int
)
