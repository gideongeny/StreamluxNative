package com.streamlux.app.data.model

import androidx.compose.runtime.Stable

@Stable
data class HomeSection(
    val title: String,
    val items: List<TmdbItem>
)
