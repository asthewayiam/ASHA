package com.asha.copilot.ai

/**
 * Thrown when an ML model file required by one of the AI modules is missing
 * from internal storage.
 *
 * The [message] includes the expected file path and setup instructions so
 * developers can quickly resolve the issue.
 */
class ModelNotLoadedException(message: String) : RuntimeException(message)

