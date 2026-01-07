package com.example.restaurant.exception;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @Autowired
    private MessageSource messageSource;

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Map<String, Object>> handleBusinessException(BusinessException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", 400);
        body.put("timestamp", LocalDateTime.now());

        String en = messageSource.getMessage(ex.getMessageKey(), ex.getArgs(), Locale.ENGLISH);
        String ar = messageSource.getMessage(ex.getMessageKey(), ex.getArgs(), new Locale("ar"));
        String de = messageSource.getMessage(ex.getMessageKey(), ex.getArgs(), Locale.GERMAN);

        Map<String, String> message = new HashMap<>();
        message.put("en", en);
        message.put("ar", ar);
        message.put("de", de);

        body.put("message", message);

        return ResponseEntity.badRequest().body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", HttpStatus.BAD_REQUEST.value());
        body.put("timestamp", LocalDateTime.now());
        body.put("message", "Validation failed");

        List<Map<String, Object>> errors = new ArrayList<>();
        
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            Map<String, Object> errorDetail = new HashMap<>();
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            
            errorDetail.put("field", fieldName);
            errorDetail.put("message", errorMessage);
            errorDetail.put("rejectedValue", ((FieldError) error).getRejectedValue());
            
            errors.add(errorDetail);
        });
        
        body.put("errors", errors);
        
        return ResponseEntity.badRequest().body(body);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, Object>> handleConstraintViolationException(ConstraintViolationException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", HttpStatus.BAD_REQUEST.value());
        body.put("timestamp", LocalDateTime.now());
        body.put("message", "Validation failed");

        List<Map<String, Object>> errors = new ArrayList<>();
        
        Set<ConstraintViolation<?>> violations = ex.getConstraintViolations();
        for (ConstraintViolation<?> violation : violations) {
            Map<String, Object> errorDetail = new HashMap<>();
            String fieldName = violation.getPropertyPath().toString();
            String errorMessage = violation.getMessage();
            
            errorDetail.put("field", fieldName);
            errorDetail.put("message", errorMessage);
            errorDetail.put("rejectedValue", violation.getInvalidValue());
            
            errors.add(errorDetail);
        }
        
        body.put("errors", errors);
        
        return ResponseEntity.badRequest().body(body);
    }
}

