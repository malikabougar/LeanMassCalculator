package com.example.leanmasscalculator_v1.utils

import java.security.MessageDigest

object HashUtils {
    fun sha256(input: String): String {
        return try {
            val digest = MessageDigest.getInstance("SHA-256")
            val hash = digest.digest(input.toByteArray())
            hash.joinToString("") { "%02x".format(it) }
        } catch (e: Exception) {
            input
        }
    }
}
