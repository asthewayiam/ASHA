package com.asha.copilot.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.asha.copilot.data.entity.Patient
import com.asha.copilot.data.entity.Visit
import com.asha.copilot.data.repository.PatientRepository
import com.asha.copilot.data.repository.VisitRepository
import kotlinx.coroutines.launch

class PatientViewModel(
    private val patientRepository: PatientRepository,
    private val visitRepository: VisitRepository
) : ViewModel() {

    private val _patient = MutableLiveData<Patient?>()
    val patient: LiveData<Patient?> = _patient
    
    private val _patientId = MutableLiveData<String>()
    
    var visits: LiveData<List<Visit>> = MutableLiveData(emptyList())

    fun loadPatient(id: String) {
        _patientId.value = id
        viewModelScope.launch {
            _patient.value = patientRepository.getById(id)
        }
        visits = visitRepository.observeVisitsForPatient(id).asLiveData()
    }
}

class PatientViewModelFactory(
    private val patientRepository: PatientRepository,
    private val visitRepository: VisitRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PatientViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PatientViewModel(patientRepository, visitRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

