package com.example.lab2artspace.data

import com.example.lab2artspace.R

object ArtworkRepository {
    val artworks: List<Artwork> = listOf(
        Artwork(
            imageResId = R.drawable.art_1,
            titleResId = R.string.artwork_1_title,
            authorYearResId = R.string.artwork_1_author_year,
            imageContentDescResId = R.string.artwork_1_image_cd
        ),
        Artwork(
            imageResId = R.drawable.art_2,
            titleResId = R.string.artwork_2_title,
            authorYearResId = R.string.artwork_2_author_year,
            imageContentDescResId = R.string.artwork_2_image_cd
        ),
        Artwork(
            imageResId = R.drawable.art_3,
            titleResId = R.string.artwork_3_title,
            authorYearResId = R.string.artwork_3_author_year,
            imageContentDescResId = R.string.artwork_3_image_cd
        )
    )
}