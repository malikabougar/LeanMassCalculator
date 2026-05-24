package com.example.leanmasscalculator_v1.models

data class Calculation(
    val id: Int = 0,
    val userId: Int,
    val poids: Double,
    val taille: Double,
    val genre: String,
    val lbm: Double,
    val satisfaisant: Boolean,
    val dateTime: String
)
