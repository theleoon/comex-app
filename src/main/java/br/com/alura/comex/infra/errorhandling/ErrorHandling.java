package br.com.alura.comex.infra.errorhandling;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.persistence.EntityNotFoundException;

@RestControllerAdvice
public class ErrorHandling {
    
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity handleNotFound(EntityNotFoundException e){
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity handleNotValid(MethodArgumentNotValidException e){
        var errors = e.getFieldErrors();
        return ResponseEntity.badRequest().body(errors.stream().map(ReturnValidationError::new)); 
    }
    
    @ExceptionHandler(ValidationError.class)
    public ResponseEntity handleCustomNotValid(ValidationError e){
        var errors = e.getMessage();
        return ResponseEntity.badRequest().body(errors); 
    }

    private record ReturnValidationError(String field, String message) {
        public ReturnValidationError(FieldError error) {
            this(error.getField(), error.getDefaultMessage());
        }
    }
}
