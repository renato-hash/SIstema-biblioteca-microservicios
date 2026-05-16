package com.biblioteca.microservicio_inventario.exception;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> manejarTodo(Exception e) {
        return ResponseEntity.internalServerError().body("Error en el Inventario");
    }
}