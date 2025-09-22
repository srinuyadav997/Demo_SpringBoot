package org.example.demoexceptions;

import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    public String handleException(Exception e) {
        return "Exception occurred: " + e.getMessage();
    }
    public String handleRuntimeException(RuntimeException e) {
        return "Runtime Exception occurred: " + e.getMessage();
    }
}
