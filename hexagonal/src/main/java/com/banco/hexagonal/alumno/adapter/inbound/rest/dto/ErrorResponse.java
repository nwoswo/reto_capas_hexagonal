package com.banco.hexagonal.alumno.adapter.inbound.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Respuesta de error estándar de la API")
public record ErrorResponse(
    
    @Schema(description = "Código de estado HTTP", example = "400")
    int status,
    
    @Schema(description = "Tipo de error", example = "VALIDATION_ERROR")
    String error,
    
    @Schema(description = "Mensaje principal del error", example = "Error de validación en los datos enviados")
    String message,
    
    @Schema(description = "Lista de errores específicos", example = "[\"El nombre no puede estar vacío\", \"La edad debe ser positiva\"]")
    List<String> details,
    
    @Schema(description = "Ruta donde ocurrió el error", example = "/api/alumnos")
    String path,
    
    @Schema(description = "Timestamp del error", example = "2024-01-15T10:30:00")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    LocalDateTime timestamp
) {
    

    public static ErrorResponse of(int status, String error, String message, String path) {
        return new ErrorResponse(
            status, 
            error, 
            message, 
            List.of(message), 
            path, 
            LocalDateTime.now()
        );
    }
    

    public static ErrorResponse of(int status, String error, String message, List<String> details, String path) {
        return new ErrorResponse(
            status, 
            error, 
            message, 
            details, 
            path, 
            LocalDateTime.now()
        );
    }
}