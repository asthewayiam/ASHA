package com.asha.copilot.ai

object MockGemmaRunner {
    fun generateAnswer(query: String): String {
        val lowerQuery = query.lowercase()
        return when {
            lowerQuery.contains("bp") || lowerQuery.contains("blood pressure") -> 
                "BP above 140/90 with headache is a danger sign. Refer immediately to CHC. Record BP reading and time of referral in the ANC register."
            lowerQuery.contains("anaemia") || lowerQuery.contains("anemia") || lowerQuery.contains("haemoglobin") -> 
                "Haemoglobin below 7g/dL is severe anaemia. Give IFA tablets, refer to PHC, and advise iron-rich foods like jaggery and green vegetables."
            lowerQuery.contains("oedema") || lowerQuery.contains("swelling") -> 
                "Swelling of face and hands in third trimester is a danger sign. Refer to CHC immediately. Do not give any medication."
            lowerQuery.contains("fetal movement") || lowerQuery.contains("movement") -> 
                "Absent fetal movements for 12 hours requires immediate referral to FRU. Note time last movement was felt."
            else -> 
                "Please consult your supervisor or the nearest PHC for guidance on this case."
        }
    }
}

