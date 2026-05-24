package com.example.leanmasscalculator_v1.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs  = getSharedPreferences("leanmass_prefs", MODE_PRIVATE)
        val userId = prefs.getInt("user_id", -1)

        val target = if (userId != -1) CalculatorActivity::class.java
                     else              LoginActivity::class.java

        startActivity(Intent(this, target))
        finish()
    }
}
