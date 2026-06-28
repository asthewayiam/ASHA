# ASHA Copilot - 3-Minute Z Fold Demo Script

**Theme:** Empowering frontline health workers with offline AI on foldable devices.

## Setup (Pre-demo)
- Ensure the app is installed and opened on the inner (unfolded) screen of the Galaxy Z Fold.
- Verify that the 3 seeded patients are loaded: Sunita Devi (High Risk), Radha Kumari (Medium Risk), Priya Singh (Low Risk).
- Ensure Wi-Fi is OFF to demonstrate full offline capabilities.

## 0:00 - 0:30: Introduction & Dashboard
**Speaker:** "Meet ASHA Copilot, an offline-first assistant built for frontline health workers in rural areas with zero internet connectivity. On this Galaxy Z Fold, the expansive inner screen gives us a beautiful, tablet-like dashboard where we can instantly see our priority patients."
**Action:** 
1. Open the app on the inner screen.
2. Point out the dashboard sorting: Sunita Devi automatically appears at the top marked with a red "HIGH RISK" badge because of the on-device risk classifier.

## 0:30 - 1:30: The Visit & Edge AI Vitals
**Speaker:** "Let's conduct a home visit for Sunita. Since she's high risk, the ASHA worker needs to be thorough, but data entry is tedious. We've solved this with multimodal Edge AI."
**Action:**
1. Tap on **Sunita Devi** to open her patient profile.
2. Tap **New Visit**.
3. Point out the Voice Input button. "Instead of typing, the worker just speaks."
4. *(Simulated Voice Input)* Tap the Voice Input button. Explain: "Our on-device Whisper model transcribes speech locally, and an edge NER model maps it directly into the vitals fields—no typing required."
5. Tap **Check Risk**. "The local ML model analyzes the new vitals (like her high BP of 150/95 and severe anemia) and instantly flags her risk tier."

## 1:30 - 2:30: Offline RAG (Retrieval-Augmented Generation)
**Speaker:** "The ASHA worker knows Sunita is high risk, but what exactly does the NRHM protocol say she should do right now? Usually, this means flipping through heavy physical manuals. Let's ask the Copilot instead—completely offline."
**Action:**
1. Tap the **Ask Copilot** floating action button to open the bottom sheet.
2. Type or select the query: *"Patient has BP 150/95 and severe oedema in third trimester."*
3. Hit Send.
**Speaker:** "Using an on-device FAISS vector database embedded with the 500-page NRHM manual, and the Gemma 2B 4-bit model running locally, the Copilot instantly generates a grounded answer."
**Action:** 
4. Read the generated answer aloud: *"Swelling of face and hands in third trimester is a danger sign. Refer to CHC immediately. Do not give any medication."*

## 2:30 - 3:00: Seamless Sync & Conclusion
**Speaker:** "The visit is saved locally. But what happens when the worker goes back to the PHC and finally gets Wi-Fi? Our CRDT-based sync engine ensures that no data is ever lost or overwritten by conflicting edits."
**Action:**
1. Tap **Save Visit** and return to the dashboard.
2. Fold the device closed to show the seamless transition to the cover screen.
**Speaker:** "ASHA Copilot brings the power of Generative AI out of the cloud and directly into the hands of the people saving lives in the most remote corners of the world."
