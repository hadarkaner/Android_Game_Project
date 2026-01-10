package com.example.hw_3.data

data class ScoreItem(
    val playerName: String,
    val km: Double,
    val ballPoints: Int,
    val latitude: Double,
    val longitude: Double,
    val date: Long = System.currentTimeMillis()
)