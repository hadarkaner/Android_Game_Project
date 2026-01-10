package com.example.hw_3.data

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.hw_3.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ScoreAdapter(
    private val scores: List<ScoreItem>,
    private val onItemClick: (ScoreItem) -> Unit
) : RecyclerView.Adapter<ScoreAdapter.ScoreViewHolder>() {
    class ScoreViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtRank: TextView = view.findViewById(R.id.txtRank)
        val txtScore: TextView = view.findViewById(R.id.txtScore)
        val txtDate: TextView = view.findViewById(R.id.txtDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScoreViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_score, parent, false)
        return ScoreViewHolder(view)
    }

    override fun onBindViewHolder(holder: ScoreViewHolder, position: Int) {
        val item = scores[position]

        holder.txtRank.text = "${position + 1}. ${item.playerName}"
        holder.txtScore.text = String.format("%.1f km | ⚽ %d", item.km, item.ballPoints)

        val sdf = SimpleDateFormat("dd/MM/yy HH:mm", Locale.getDefault())
        holder.txtDate.text = sdf.format(Date(item.date))

        holder.itemView.setOnClickListener { onItemClick(item) }
    }

    override fun getItemCount() = scores.size
}