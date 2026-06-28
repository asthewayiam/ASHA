# ASHA Copilot - Top 5 Pitch Points for Judges

Here are the 5 core technical differentiators to highlight during the pitch:

## 1. 100% Offline Edge Generative AI
Unlike standard AI wrapper apps, ASHA Copilot runs its entire intelligence stack locally on the device. We are leveraging **Gemma 2B (4-bit quantized)** via TFLite and ONNX Runtime to provide real-time, completely offline GenAI capabilities in regions with zero internet connectivity.

## 2. On-Device RAG with FAISS Vector DB
We've distilled 500+ pages of complex NRHM protocols into an optimized, offline **FAISS vector database**. By embedding user queries locally (using `MiniLM-L12-v2`) and searching this offline corpus, we ground the LLM's responses strictly in official medical guidelines, effectively eliminating hallucination.

## 3. Multimodal Data Entry (Voice + Vision)
We drastically reduce data entry friction for health workers. Using an on-device **Whisper tiny model** for ASR, combined with local NER (Named Entity Recognition) extraction, a worker can simply speak the vitals in natural language, and the app automatically maps the values to the correct clinical fields.

## 4. Conflict-Free Replicated Data Types (CRDTs)
Traditional last-write-wins synchronization causes data loss in rural, intermittently connected environments. We built a robust **CRDT-based sync engine** using logical Vector Clocks. This guarantees mathematical eventual consistency when multiple health workers interact with the same patient record offline before syncing back to the cloud.

## 5. Optimized for Foldables (Galaxy Z Fold)
The architecture takes full advantage of the **Galaxy Z Fold's dual screens**. The app uses the expansive inner screen to provide a comprehensive, tablet-class dashboard for complex patient data and RAG interactions, while elegantly adapting to the cover screen for quick, on-the-go data entry during actual home visits.
