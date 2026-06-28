package com.asha.copilot.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.asha.copilot.R
import com.asha.copilot.data.entity.Visit
import com.asha.copilot.databinding.ItemVisitTimelineBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class VisitAdapter : ListAdapter<Visit, VisitAdapter.VisitViewHolder>(VisitDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VisitViewHolder {
        val binding = ItemVisitTimelineBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VisitViewHolder(binding)
    }

    override fun onBindViewHolder(holder: VisitViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class VisitViewHolder(private val binding: ItemVisitTimelineBinding) : RecyclerView.ViewHolder(binding.root) {

        private val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

        fun bind(visit: Visit) {
            val dateStr = dateFormat.format(Date(visit.visitDate))
            binding.tvVisitDate.text = "$dateStr - ${visit.visitType}"
            binding.tvVisitNotes.text = visit.notes ?: "No notes provided."

            val badgeRes = when (visit.riskTierAtVisit) {
                "HIGH" -> R.drawable.risk_badge_high
                "MEDIUM" -> R.drawable.risk_badge_medium
                else -> R.drawable.risk_badge_low
            }
            binding.timelineDot.setImageResource(badgeRes)
        }
    }
}

class VisitDiffCallback : DiffUtil.ItemCallback<Visit>() {
    override fun areItemsTheSame(oldItem: Visit, newItem: Visit): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Visit, newItem: Visit): Boolean {
        return oldItem == newItem
    }
}

