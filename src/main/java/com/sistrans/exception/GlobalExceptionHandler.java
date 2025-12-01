package com.sistrans.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsuarioDuplicadoException.class)
    public ResponseEntity<Map<String, String>> handleUsuarioDuplicado(UsuarioDuplicadoException ex) {
        Map<String, String> body = new HashMap<>();
        body.put("error", "USUARIO_DUPLICADO");
        body.put("mensaje", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body); // 409
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<Map<String, String>> handleDuplicateKey(DuplicateKeyException ex) {
        Map<String, String> body = new HashMap<>();
        body.put("error", "USUARIO_DUPLICADO_DB");
        body.put("mensaje", "Ya existe un usuario con el mismo id o cédula en la base de datos.");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }
}
