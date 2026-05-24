package com.example.leanmasscalculator_v1.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import com.example.leanmasscalculator_v1.R
import com.example.leanmasscalculator_v1.database.DatabaseHelper
import com.example.leanmasscalculator_v1.databinding.ActivityCalculatorBinding
import com.example.leanmasscalculator_v1.models.Calculation
import com.example.leanmasscalculator_v1.utils.LBMCalculator
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CalculatorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculatorBinding
    private lateinit var db: DatabaseHelper
    private var userId    = -1
    private var userGenre = "homme"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculatorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs  = getSharedPreferences("leanmass_prefs", MODE_PRIVATE)
        userId     = prefs.getInt("user_id", -1)
        userGenre  = prefs.getString("user_genre", "homme") ?: "homme"

        db = DatabaseHelper(this)

        binding.tvGenre.text = "Genre : ${userGenre.replaceFirstChar { it.uppercase() }}"

        binding.btnCalculer.setOnClickListener { handleCalculate() }

        binding.btnHistorique.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            getSharedPreferences("leanmass_prefs", MODE_PRIVATE).edit().clear().apply()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun handleCalculate() {
        val sPoids  = binding.etPoids.text.toString().trim()
        val sTaille = binding.etTaille.text.toString().trim()

        if (sPoids.isEmpty() || sTaille.isEmpty()) {
            Toast.makeText(this, "Saisissez le poids et la taille", Toast.LENGTH_SHORT).show()
            return
        }

        val poids  = sPoids.toDoubleOrNull()
        val taille = sTaille.toDoubleOrNull()

        if (poids == null || poids <= 0 || taille == null || taille <= 0) {
            Toast.makeText(this, "Valeurs invalides", Toast.LENGTH_SHORT).show()
            return
        }

        val lbm          = LBMCalculator.calculer(poids, taille, userGenre)
        val satisfaisant = LBMCalculator.estSatisfaisant(lbm, userGenre)
        val dateTime     = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())

        binding.cardResult.isVisible = true
        binding.tvLBM.text = String.format(Locale.getDefault(), "LBM = %.2f kg", lbm)
        binding.tvStatut.text = if (satisfaisant) "Résultat satisfaisant" else "Résultat à surveiller"

        if (satisfaisant) {
            binding.ivIcone.setImageResource(R.drawable.ic_check)
            binding.cardResult.setCardBackgroundColor(ContextCompat.getColor(this, R.color.green_light))
            binding.tvStatut.setTextColor(ContextCompat.getColor(this, R.color.green_dark))
        } else {
            binding.ivIcone.setImageResource(R.drawable.ic_warning)
            binding.cardResult.setCardBackgroundColor(ContextCompat.getColor(this, R.color.orange_light))
            binding.tvStatut.setTextColor(ContextCompat.getColor(this, R.color.orange_dark))
        }

        val norme = if (userGenre == "homme") LBMCalculator.NORME_HOMME else LBMCalculator.NORME_FEMME
        binding.tvNorme.text = "Norme : ≥ $norme kg"

        val calc = Calculation(
            userId       = userId,
            poids        = poids,
            taille       = taille,
            genre        = userGenre,
            lbm          = lbm,
            satisfaisant = satisfaisant,
            dateTime     = dateTime
        )
        db.insertCalculation(calc)
    }
}
