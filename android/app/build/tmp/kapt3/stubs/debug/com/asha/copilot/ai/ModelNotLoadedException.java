package com.asha.copilot.ai;

/**
 * Thrown when an ML model file required by one of the AI modules is missing
 * from internal storage.
 *
 * The [message] includes the expected file path and setup instructions so
 * developers can quickly resolve the issue.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/asha/copilot/ai/ModelNotLoadedException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", "", "(Ljava/lang/String;)V", "app_debug"})
public final class ModelNotLoadedException extends java.lang.RuntimeException {
    
    public ModelNotLoadedException(@org.jetbrains.annotations.NotNull()
    java.lang.String message) {
        super();
    }
}