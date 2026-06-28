package com.asha.copilot.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.lifecycleScope
import com.asha.copilot.data.entity.Patient
import com.asha.copilot.data.repository.OfflineRepository
import kotlinx.coroutines.launch
import java.util.UUID

class AddPatientDialog : DialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Toast.makeText(context, "Add Patient Dialog UI needs layout", Toast.LENGTH_SHORT).show()
        dismiss()
        return super.onCreateView(inflater, container, savedInstanceState)
    }
    
    private fun savePatient(name: String, village: String) {
        val patient = Patient(
            id = UUID.randomUUID().toString(),
            fullName = name,
            village = village,
            subCenter = "Default SubCenter",
            age = 25,
            gender = "Female",
            isPregnant = true,
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis(),
            vectorClock = "{}"
        )
        
        lifecycleScope.launch {
            val offlineRepo = OfflineRepository(requireContext())
            offlineRepo.patients.save(patient)
            dismiss()
        }
    }
}

