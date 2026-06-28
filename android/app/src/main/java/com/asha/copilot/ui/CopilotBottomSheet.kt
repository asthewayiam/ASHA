package com.asha.copilot.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.asha.copilot.ai.RAGEngine
import com.asha.copilot.databinding.BottomSheetCopilotBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CopilotBottomSheet : BottomSheetDialogFragment() {

    private var _binding: BottomSheetCopilotBinding? = null
    private val binding get() = _binding!!
    private val scope = CoroutineScope(Dispatchers.IO)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomSheetCopilotBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSend.setOnClickListener {
            val query = binding.etQuestion.text.toString()
            if (query.isNotBlank()) {
                askCopilot(query)
            }
        }
        
        binding.btnMic.setOnClickListener {
            Toast.makeText(context, "Voice input not fully implemented yet.", Toast.LENGTH_SHORT).show()
        }
    }

    private fun askCopilot(query: String) {
        binding.progressBar.visibility = View.VISIBLE
        binding.tvAnswer.text = "Thinking..."
        
        scope.launch {
            try {
                val response = RAGEngine.query(query)
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    binding.tvAnswer.text = response.answer
                    // TODO: Update RecyclerView with sources
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    binding.tvAnswer.text = "Error: ${e.message}\nPlease consult your supervisor."
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

