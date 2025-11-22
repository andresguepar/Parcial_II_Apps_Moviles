package com.example.parcialiiappsmoviles

import kotlinx.serialization.Serializable

@Serializable
data class TechEvent(
    val id: Int,
    val title: String,
    val shortDescription: String,
    val detailedDescription: String,
    val imageUrl: String,
    val date: String,
    val location: String,
    val capacity: Int
)
