# LiteRT / TFLite
-keep class org.tensorflow.lite.** { *; }
-keepclassmembers class org.tensorflow.lite.** { *; }

# ONNX Runtime
-keep class ai.onnxruntime.** { *; }
-keepclassmembers class ai.onnxruntime.** { *; }

# FAISS (assuming a JNI wrapper)
-keep class com.asha.copilot.ai.faiss.** { *; }
-keepclassmembers class com.asha.copilot.ai.faiss.** { *; }

# Gson (used for CRDT vector clocks)
-keep class com.google.gson.** { *; }
-keepclassmembers class com.google.gson.** { *; }
-keep class com.asha.copilot.data.entity.** { *; }
