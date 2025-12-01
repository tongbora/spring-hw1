package com.example.homework.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

public class HandleException {


    public ResponseEntity<?> handleResponseStatusException(ResponseStatusException responseStatusException){
        Map<String, Object> error = new HashMap<>();
        error.put("status", responseStatusException.getStatusCode().value());
        error.put("message", responseStatusException.getReason());
        error.put("timestamp", System.currentTimeMillis());
        return new ResponseEntity<>(error, responseStatusException.getStatusCode());

    }
}
