package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleException(Exception ex) {

        Map<String, Object> error = new HashMap<>();

        String msg = ex.getMessage();

        if (msg != null && msg.contains("Duplicate entry")) {

            error.put("status", 409);

            if (msg.contains("INSERT INTO franquicia")) {
                error.put("message", "La franquicia ya existe");
            } else if (msg.contains("INSERT INTO sucursal")) {
                error.put("message", "La sucursal ya existe en esta franquicia");
            } else if (msg.contains("INSERT INTO producto")) {
                error.put("message", "El producto ya existe en esta sucursal");
            } else {
                error.put("message", "El recurso ya existe");
            }

            return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
        }

        error.put("status", 500);
        error.put("message", "Error interno del servidor");

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> handleResponseStatusException(ResponseStatusException ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("status", ex.getStatus().value());
        error.put("message", ex.getReason());
        return ResponseEntity.status(ex.getStatus()).body(error);
    }
}
