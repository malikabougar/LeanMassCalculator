package com.example.leanmasscalculator_v1.utils

object LBMCalculator {

    const val NORME_HOMME = 38.0
    const val NORME_FEMME = 24.0

    fun calculer(poids: Double, taille: Double, genre: String): Double {
        return if (genre.equals("homme", ignoreCase = true)) {
            (0.407 * poids) + (0.267 * taille) - 19.2
        } else {
            (0.252 * poids) + (0.473 * taille) - 48.3
        }
    }

    fun estSatisfaisant(lbm: Double, genre: String): Boolean {
        return if (genre.equals("homme", ignoreCase = true)) {
            lbm >= NORME_HOMME
        } else {
            lbm >= NORME_FEMME
        }
    }
}
