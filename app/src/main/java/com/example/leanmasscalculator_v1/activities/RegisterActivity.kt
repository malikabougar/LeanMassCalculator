package com.example.leanmasscalculator_v1.activities

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.leanmasscalculator_v1.R
import com.example.leanmasscalculator_v1.database.DatabaseHelper
import com.example.leanmasscalculator_v1.databinding.ActivityRegisterBinding
import com.example.leanmasscalculator_v1.models.User
import com.example.leanmasscalculator_v1.utils.HashUtils

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db = DatabaseHelper(this)

        binding.btnRegister.setOnClickListener { handleRegister() }
        binding.tvLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun handleRegister() {
        val email    = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmail.error = "Email invalide"; return
        }
        if (password.length < 6) {
            binding.etPassword.error = "Minimum 6 caractères"; return
        }

        val genre = when (binding.rgGenre.checkedRadioButtonId) {
            R.id.rbHomme -> "homme"
            R.id.rbFemme -> "femme"
            else -> {
                Toast.makeText(this, "Sélectionnez votre genre", Toast.LENGTH_SHORT).show()
                return
            }
        }

        if (db.emailExists(email)) {
            binding.etEmail.error = "Email déjà utilisé"; return
        }

        val user = User(email = email, passwordHash = HashUtils.sha256(password), genre = genre)
        val id   = db.insertUser(user)

        if (id != -1L) {
            Toast.makeText(this, "Compte créé avec succès !", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        } else {
            Toast.makeText(this, "Erreur lors de la création du compte", Toast.LENGTH_SHORT).show()
        }
    }
}
