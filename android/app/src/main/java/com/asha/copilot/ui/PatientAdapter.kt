package com.asha.copilot.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.asha.copilot.R
import com.asha.copilot.data.entity.Patient
import com.asha.copilot.databinding.ItemPatientBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PatientAdapter(private val onClick: (String) -> Unit) :
    ListAdapter<Patient, PatientAdapter.PatientViewHolder>(PatientDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PatientViewHolder {
        val binding = ItemPatientBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PatientViewHolder(binding, onClick)
    }

    override fun onBindViewHolder(holder: PatientViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class PatientViewHolder(
        private val binding: ItemPatientBinding,
        private val onClick: (String) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        private val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

        fun bind(patient: Patient) {
            binding.root.setOnClickListener { onClick(patient.id) }
            binding.tvPatientName.text = patient.fullName
            binding.tvVillage.text = "Village: ${patient.village}"
            
            // Assume we update the updatedAt field on every visit
            val dateStr = dateFormat.format(Date(patient.updatedAt))
            binding.tvLastVisitDate.text = "Last updated: $dateStr"

            val badgeRes = when (patient.riskTier) {
                "HIGH" -> R.drawable.risk_badge_high
                "MEDIUM" -> R.drawable.risk_badge_medium
                else -> R.drawable.risk_badge_low
            }
            binding.ivRiskBadge.setImageResource(badgeRes)
        }
    }
}

class PatientDiffCallback : DiffUtil.ItemCallback<Patient>() {
    override fun areItemsTheSame(oldItem: Patient, newItem: Patient): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Patient, newItem: Patient): Boolean {
        return oldItem == newItem
    }
}

