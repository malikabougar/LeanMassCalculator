package com.example.leanmasscalculator_v1.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.leanmasscalculator_v1.R
import com.example.leanmasscalculator_v1.models.Calculation
import java.util.Locale

class CalculationAdapter(
    private val list: MutableList<Calculation>,
    private val onDelete: (Int) -> Unit
) : RecyclerView.Adapter<CalculationAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvDate:    TextView = itemView.findViewById(R.id.tvDate)
        val tvInfo:    TextView = itemView.findViewById(R.id.tvInfo)
        val tvLBM:     TextView = itemView.findViewById(R.id.tvLBM)
        val tvStatut:  TextView = itemView.findViewById(R.id.tvStatut)
        val btnDelete: Button   = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_calculation, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val calc = list[position]

        holder.tvDate.text = calc.dateTime
        holder.tvInfo.text = String.format(
            Locale.getDefault(),
            "%s  |  Poids : %.1f kg  |  Taille : %.0f cm",
            calc.genre.replaceFirstChar { it.uppercase() },
            calc.poids,
            calc.taille
        )
        holder.tvLBM.text = String.format(Locale.getDefault(), "LBM = %.2f kg", calc.lbm)

        if (calc.satisfaisant) {
            holder.tvStatut.text = "✅  Résultat satisfaisant"
            holder.tvStatut.setTextColor(holder.itemView.context.getColor(R.color.green_dark))
        } else {
            holder.tvStatut.text = "⚠️  Résultat à surveiller"
            holder.tvStatut.setTextColor(holder.itemView.context.getColor(R.color.orange_dark))
        }

        holder.btnDelete.setOnClickListener { onDelete(calc.id) }
    }

    override fun getItemCount(): Int = list.size
}
