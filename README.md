# ASHA Copilot

An offline-first Android app for ASHA (Accredited Social Health Activist) frontline health workers in rural India.

## Features
- **Offline-First Data**: Room DB with CRDT vector clocks for conflict resolution.
- **RAG Copilot**: Gemma 2B running on-device for protocol Q&A using FAISS vector search.
- **Voice Input**: Whisper tiny for transcribing spoken vitals.
- **Risk Classifier**: XGBoost model for pregnancy risk assessment.
- **Anaemia Detection**: MobileNetV3 for conjunctiva pallor classification.
- **Encrypted Sync**: AES-256-GCM encrypted background sync via WorkManager.

## Project Structure
- `/corpus`: Python pipeline to process NRHM PDF protocols into a FAISS vector index.
- `/android`: The Kotlin Android app.
- `/models`: Directory for the on-device ML model files (not bundled in Git).

## Setup Instructions

### 1. Download Model Files
Because the AI models are large, they are not bundled in the repository or APK. You must download them manually and place them in the `models/` folder:
- `gemma-2b-it-q4.tflite`
- `minilm-l12-v2.onnx`
- `xgboost-risk.tflite`
- `whisper-tiny.tflite`
- `mobilenetv3-anaemia.tflite`

On first launch, or via adb, these should be placed in the app's `filesDir/models/`.

### 2. Run the Corpus Pipeline
To generate the protocol vector index from new PDFs:
1. Place your NRHM protocol PDFs in `corpus/pdfs/`.
2. Install Python dependencies: `pip install -r corpus/requirements.txt`.
3. Run extraction: `python corpus/extract.py`
4. Run chunking: `python corpus/chunk.py`
5. Run embedding: `python corpus/embed.py`

This will output `nrhm_index.faiss` and `chunks.json` in `corpus/output/`. Copy these two files into the Android app's `assets/` directory before building the app.

### 3. Build the Android App
Open the `android/` folder in Android Studio and build the project. Ensure you have SDK 35 installed.

## Adding New Protocols
To add new medical protocols:
1. Drop the new PDF into `corpus/pdfs/`.
2. Re-run the full Python pipeline.
3. Replace the old `.faiss` and `.json` files in the Android `assets/` folder with the newly generated ones.
4. Rebuild the app or push the updated index to devices via a background sync process.
