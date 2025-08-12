package com.banco.capas.alumno.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Respuesta estándar para errores de la API")
public record ErrorResponse(
    
    @Schema(description = "Código de error", example = "ALUMNO_YA_EXISTE")
    String error,
    
    @Schema(description = "Mensaje descriptivo del error", example = "Ya existe un alumno con el ID: 1")
    String message,
    
    @Schema(description = "Timestamp cuando ocurrió el error", example = "2023-12-08T10:30:00")
    LocalDateTime timestamp,
    
    @Schema(description = "Path del endpoint donde ocurrió el error", example = "/api/alumnos")
    String path,
    
    @Schema(description = "Detalles adicionales del error (en caso de errores de validación)")
    List<String> details
) {

    public static ErrorResponse of(String error, String message, String path) {
        return new ErrorResponse(
                error,
                message,
                LocalDateTime.now(),
                path,
                null
        );
    }
    

    public static ErrorResponse of(String error, String message, String path, List<String> details) {
        return new ErrorResponse(
                error,
                message,
                LocalDateTime.now(),
                path,
                details
        );
    }
}
