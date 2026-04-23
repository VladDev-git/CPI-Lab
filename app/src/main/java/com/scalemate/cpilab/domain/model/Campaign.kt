package com.scalemate.cpilab.domain.model

data class Campaign(
    val id: Long,
    val name: String,
    val source: String,
    val geo: String,
    val isFavorite: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)