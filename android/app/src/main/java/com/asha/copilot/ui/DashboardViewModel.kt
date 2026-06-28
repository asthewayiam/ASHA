package com.asha.copilot.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import com.asha.copilot.data.entity.Patient
import com.asha.copilot.data.repository.PatientRepository

class DashboardViewModel(private val repository: PatientRepository) : ViewModel() {

    // Converts Flow to LiveData for the UI
    val patients: LiveData<List<Patient>> = repository.observeAll().asLiveData()

}

class DashboardViewModelFactory(private val repository: PatientRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DashboardViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DashboardViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

