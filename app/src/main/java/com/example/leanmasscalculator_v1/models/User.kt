package com.example.leanmasscalculator_v1.models

data class User(
    val id: Int = 0,
    val email: String,
    val passwordHash: String,
    val genre: String
)
