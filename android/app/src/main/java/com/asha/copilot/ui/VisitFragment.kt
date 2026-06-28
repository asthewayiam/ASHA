package com.asha.copilot.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.asha.copilot.ai.ASRPipeline
import com.asha.copilot.ai.AnaemiaDetector
import com.asha.copilot.ai.NERMapper
import com.asha.copilot.ai.RiskClassifier
import com.asha.copilot.databinding.FragmentVisitBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class VisitFragment : Fragment() {

    private var _binding: FragmentVisitBinding? = null
    private val binding get() = _binding!!
    private var patientId: String = ""

    companion object {
        private const val ARG_PATIENT_ID = "arg_patient_id"

        fun newInstance(patientId: String): VisitFragment {
            return VisitFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PATIENT_ID, patientId)
                }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVisitBinding.inflate(inflater, container, false)
        patientId = arguments?.getString(ARG_PATIENT_ID) ?: ""
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupListeners()
    }

    private fun setupListeners() {
        binding.btnVoiceInput.setOnClickListener {
            handleVoiceInput()
        }

        binding.btnCheckAnaemia.setOnClickListener {
            handleCheckAnaemia()
        }

        binding.btnCheckRisk.setOnClickListener {
            handleCheckRisk()
        }

        binding.fabAskCopilot.setOnClickListener {
            val bottomSheet = CopilotBottomSheet()
            bottomSheet.show(parentFragmentManager, "CopilotBottomSheet")
        }
        
        binding.btnSaveVisit.setOnClickListener {
            saveVisit()
        }
    }

    private fun handleVoiceInput() {
        binding.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                // Placeholder for recording and transcription
                val result = ASRPipeline.recordAndTranscribe()
                val vitals = NERMapper.mapToVitals(result.text)
                
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    vitals.bpSystolic?.let { binding.etBpSystolic.setText(it.toString()) }
                    vitals.bpDiastolic?.let { binding.etBpDiastolic.setText(it.toString()) }
                    vitals.haemoglobin?.let { binding.etHaemoglobin.setText(it.toString()) }
                    vitals.weight?.let { binding.etWeight.setText(it.toString()) }
                    vitals.gestationalAge?.let { binding.etGestationalAge.setText(it.toString()) }
                    vitals.temperature?.let { binding.etTemperature.setText(it.toString()) }
                    Toast.makeText(context, "Voice input processed.", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun handleCheckAnaemia() {
        // Placeholder for camera capture logic
        Toast.makeText(context, "Camera capture not fully implemented yet.", Toast.LENGTH_SHORT).show()
    }

    private fun handleCheckRisk() {
        binding.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                // Dummy values for now - would normally pull from edit texts
                val input = RiskClassifier.RiskInput(
                    bpSystolic = binding.etBpSystolic.text.toString().toFloatOrNull() ?: 120f,
                    bpDiastolic = binding.etBpDiastolic.text.toString().toFloatOrNull() ?: 80f,
                    fundalHeight = 0f,
                    haemoglobin = binding.etHaemoglobin.text.toString().toFloatOrNull() ?: 12f,
                    oedema = if (binding.cbOedema.isChecked) 1f else 0f,
                    gestationalAgeWeeks = binding.etGestationalAge.text.toString().toFloatOrNull() ?: 0f,
                    weight = binding.etWeight.text.toString().toFloatOrNull() ?: 50f,
                    pallor = if (binding.cbPallor.isChecked) 1f else 0f,
                    previousComplications = 0f,
                    ancVisitsCount = 0f,
                    age = 25f,
                    gravida = 1f
                )
                val result = RiskClassifier.classify(input)
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(context, "Risk: ${result.tier} (Feature: ${result.topContributingFeature})", Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
    
    private fun saveVisit() {
        Toast.makeText(context, "Visit saved (Placeholder)", Toast.LENGTH_SHORT).show()
        parentFragmentManager.popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

