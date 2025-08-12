package com.banco.hexagonal.alumno.adapter.inbound.rest.advice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.server.ServerWebExchange;

import com.banco.hexagonal.alumno.adapter.inbound.rest.dto.ErrorResponse;
import com.banco.hexagonal.alumno.domain.exception.AlumnoYaExisteException;

import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;


@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(WebExchangeBindException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleValidationErrors(
            WebExchangeBindException ex, 
            ServerWebExchange exchange) {
        
        log.warn("Error de validación en endpoint: {}", exchange.getRequest().getPath().value());
        
        List<String> errors = ex.getBindingResult()
                .getAllErrors()
                .stream()
                .map(error -> {
                    if (error instanceof FieldError fieldError) {
                        return fieldError.getField() + ": " + fieldError.getDefaultMessage();
                    }
                    return error.getDefaultMessage();
                })
                .collect(Collectors.toList());
        
        ErrorResponse errorResponse = ErrorResponse.of(
            HttpStatus.BAD_REQUEST.value(),
            "VALIDATION_ERROR",
            "Error de validación en los datos enviados",
            errors,
            exchange.getRequest().getPath().value()
        );
        
        return Mono.just(ResponseEntity.badRequest().body(errorResponse));
    }
    
    /**
     * Maneja la excepción cuando un alumno ya existe
     */
    @ExceptionHandler(AlumnoYaExisteException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleAlumnoYaExisteException(
            AlumnoYaExisteException ex, 
            ServerWebExchange exchange) {
        
        log.warn("Intento de crear alumno duplicado: {}", ex.getMessage());
        
        ErrorResponse errorResponse = ErrorResponse.of(
            HttpStatus.CONFLICT.value(),
            "ALUMNO_YA_EXISTE",
            ex.getMessage(),
            exchange.getRequest().getPath().value()
        );
        
        return Mono.just(ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse));
    }
    

    
    /**
     * Maneja argumentos ilegales (reglas de negocio violadas)
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleIllegalArgumentException(
            IllegalArgumentException ex, 
            ServerWebExchange exchange) {
        
        log.error("Argumento ilegal: {}", ex.getMessage());
        
        ErrorResponse errorResponse = ErrorResponse.of(
            HttpStatus.BAD_REQUEST.value(),
            "INVALID_ARGUMENT",
            ex.getMessage(),
            exchange.getRequest().getPath().value()
        );
        
        return Mono.just(ResponseEntity.badRequest().body(errorResponse));
    }
    

    @ExceptionHandler(Exception.class)
    public Mono<ResponseEntity<ErrorResponse>> handleGenericException(
            Exception ex, 
            ServerWebExchange exchange) {
        
        log.error("Error interno del servidor", ex);
        
        ErrorResponse errorResponse = ErrorResponse.of(
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            "INTERNAL_SERVER_ERROR",
            "Error interno del servidor",
            exchange.getRequest().getPath().value()
        );
        
        return Mono.just(ResponseEntity.internalServerError().body(errorResponse));
    }
}