package com.example.leanmasscalculator_v1.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.leanmasscalculator_v1.database.DatabaseHelper
import com.example.leanmasscalculator_v1.databinding.ActivityLoginBinding
import com.example.leanmasscalculator_v1.utils.HashUtils

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db = DatabaseHelper(this)

        binding.btnLogin.setOnClickListener { handleLogin() }

        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun handleLogin() {
        val email    = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Remplissez tous les champs", Toast.LENGTH_SHORT).show()
            return
        }

        val user = db.getUserByEmail(email)

        if (user == null || user.passwordHash != HashUtils.sha256(password)) {
            Toast.makeText(this, "Email ou mot de passe incorrect", Toast.LENGTH_SHORT).show()
            return
        }

        getSharedPreferences("leanmass_prefs", MODE_PRIVATE).edit().apply {
            putInt("user_id", user.id)
            putString("user_email", user.email)
            putString("user_genre", user.genre)
            apply()
        }

        startActivity(Intent(this, CalculatorActivity::class.java))
        finish()
    }
}
