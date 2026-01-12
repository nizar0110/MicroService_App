package org.example.emsibot.web;

import org.springframework.ai.retry.NonTransientAiException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Centralizes error handling so callers do not get a generic 500 page whenever
 * the upstream AI provider rejects a request (e.g. quota exceeded).
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NonTransientAiException.class)
    ResponseEntity<Map<String, Object>> handleQuotaException(NonTransientAiException ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("error", "Upstream AI provider rejected the request");
        body.put("details", ex.getMessage());
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(body);
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
        // Check if the exception or its cause is a NonTransientAiException
        Throwable cause = ex;
        while (cause != null) {
            if (cause instanceof NonTransientAiException) {
                Map<String, Object> body = new LinkedHashMap<>();
                body.put("error", "Upstream AI provider rejected the request");
                body.put("details", cause.getMessage());
                return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(body);
            }
            cause = cause.getCause();
        }
        
        // Check if the error message indicates a 429/rate limit/quota issue
        String message = ex.getMessage();
        if (message != null && (message.contains("429") || 
                                message.contains("Too Many Requests") || 
                                message.contains("quota") || 
                                message.contains("rate limit"))) {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("error", "Upstream AI provider rejected the request (rate limit/quota exceeded)");
            body.put("details", message);
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(body);
        }
        
        // Generic error handler
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("error", "Unexpected server error");
        body.put("details", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}

