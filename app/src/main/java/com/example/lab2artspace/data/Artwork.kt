package com.example.lab2artspace.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Artwork(
    @DrawableRes val imageResId: Int,
    @StringRes val titleResId: Int,
    @StringRes val authorYearResId: Int,
    @StringRes val imageContentDescResId: Int
)