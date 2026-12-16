package se.arezoo.resenarsportal.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class FelHanterare {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> valideringsfel(MethodArgumentNotValidException ex) {
        Map<String, String> fel = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(f -> fel.put(f.getField(), f.getDefaultMessage()));
        return ResponseEntity.badRequest().body(fel);
    }
}
