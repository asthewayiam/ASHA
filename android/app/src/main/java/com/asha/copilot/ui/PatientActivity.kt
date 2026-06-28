package com.asha.copilot.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.asha.copilot.R
import com.asha.copilot.databinding.ActivityPatientBinding
import com.asha.copilot.data.repository.PatientRepository
import com.asha.copilot.data.repository.VisitRepository

class PatientActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PATIENT_ID = "extra_patient_id"
    }

    private lateinit var binding: ActivityPatientBinding
    private lateinit var viewModel: PatientViewModel
    private lateinit var adapter: VisitAdapter
    private var patientId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPatientBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { onBackPressed() }

        patientId = intent.getStringExtra(EXTRA_PATIENT_ID)

        val offlineRepo = com.asha.copilot.data.repository.OfflineRepository(this)
        val factory = PatientViewModelFactory(offlineRepo.patients, offlineRepo.visits)
        viewModel = ViewModelProvider(this, factory)[PatientViewModel::class.java]

        setupRecyclerView()
        
        patientId?.let { id ->
            viewModel.loadPatient(id)
            observeData()
        }
        
        binding.fabAddVisit.setOnClickListener {
            // Show VisitFragment
            val fragment = VisitFragment.newInstance(patientId ?: "")
            supportFragmentManager.beginTransaction()
                .replace(android.R.id.content, fragment)
                .addToBackStack(null)
                .commit()
        }
    }

    private fun setupRecyclerView() {
        adapter = VisitAdapter()
        binding.recyclerViewVisits.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewVisits.adapter = adapter
    }

    private fun observeData() {
        viewModel.patient.observe(this) { patient ->
            patient?.let {
                binding.toolbar.title = it.fullName
                binding.tvAbhaId.text = "ABHA: ${it.abhaId ?: "N/A"}"
                
                val details = mutableListOf("Age: ${it.age}")
                if (it.isPregnant) details.add("Trimester: ${it.trimester ?: "N/A"}")
                details.add("Village: ${it.village}")
                binding.tvPatientDetails.text = details.joinToString(" | ")

                val badgeRes = when (it.riskTier) {
                    "HIGH" -> R.drawable.risk_badge_high
                    "MEDIUM" -> R.drawable.risk_badge_medium
                    else -> R.drawable.risk_badge_low
                }
                binding.ivRiskBadge.setImageResource(badgeRes)
            }
        }

        viewModel.visits.observe(this) { visits ->
            adapter.submitList(visits)
        }
    }
}

