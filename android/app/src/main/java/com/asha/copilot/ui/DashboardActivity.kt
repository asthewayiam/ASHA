package com.asha.copilot.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.asha.copilot.databinding.ActivityDashboardBinding
import com.asha.copilot.data.repository.PatientRepository

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private lateinit var viewModel: DashboardViewModel
    private lateinit var adapter: PatientAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize ViewModel
        val offlineRepo = com.asha.copilot.data.repository.OfflineRepository(this)
        val factory = DashboardViewModelFactory(offlineRepo.patients) // TODO: Use proper DI
        viewModel = ViewModelProvider(this, factory)[DashboardViewModel::class.java]

        setupRecyclerView()
        setupListeners()
        observeData()
    }

    private fun setupRecyclerView() {
        adapter = PatientAdapter { patientId ->
            val intent = Intent(this, PatientActivity::class.java).apply {
                putExtra(PatientActivity.EXTRA_PATIENT_ID, patientId)
            }
            startActivity(intent)
        }
        binding.recyclerViewPatients.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewPatients.adapter = adapter
    }

    private fun setupListeners() {
        binding.fabAddPatient.setOnClickListener {
            val dialog = AddPatientDialog()
            dialog.show(supportFragmentManager, "AddPatientDialog")
        }
    }

    private fun observeData() {
        viewModel.patients.observe(this) { patients ->
            adapter.submitList(patients)
            if (patients.isEmpty()) {
                binding.tvEmptyState.visibility = View.VISIBLE
                binding.recyclerViewPatients.visibility = View.GONE
            } else {
                binding.tvEmptyState.visibility = View.GONE
                binding.recyclerViewPatients.visibility = View.VISIBLE
            }
        }
    }
}

