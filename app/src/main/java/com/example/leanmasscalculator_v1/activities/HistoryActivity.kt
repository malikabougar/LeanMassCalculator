package com.example.leanmasscalculator_v1.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.leanmasscalculator_v1.adapters.CalculationAdapter
import com.example.leanmasscalculator_v1.database.DatabaseHelper
import com.example.leanmasscalculator_v1.databinding.ActivityHistoryBinding

class HistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistoryBinding
    private lateinit var db: DatabaseHelper
    private lateinit var adapter: CalculationAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.apply {
            title = "Historique"
            setDisplayHomeAsUpEnabled(true)
        }

        val userId = getSharedPreferences("leanmass_prefs", MODE_PRIVATE).getInt("user_id", -1)
        db = DatabaseHelper(this)

        val list = db.getCalculationsByUser(userId).toMutableList()

        adapter = CalculationAdapter(list) { calcId ->
            db.deleteCalculation(calcId)
            val index = list.indexOfFirst { it.id == calcId }
            if (index != -1) {
                list.removeAt(index)
                adapter.notifyItemRemoved(index)
            }
            Toast.makeText(this, "Supprimé", Toast.LENGTH_SHORT).show()
        }

        binding.rvHistory.layoutManager = LinearLayoutManager(this)
        binding.rvHistory.adapter = adapter

        if (list.isEmpty()) {
            binding.tvEmpty.visibility = android.view.View.VISIBLE
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish(); return true
    }
}
