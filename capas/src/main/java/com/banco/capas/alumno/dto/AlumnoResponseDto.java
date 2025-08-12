package com.banco.capas.alumno.dto;

import com.banco.capas.alumno.model.EstadoAlumno;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Información de un alumno registrado en el sistema")
public record AlumnoResponseDto(
    
    @Schema(description = "Identificador único del alumno", example = "1")
    Long id,
    
    @Schema(description = "Nombre del alumno", example = "Juan")
    String nombre,
    
    @Schema(description = "Apellido del alumno", example = "Pérez")
    String apellido,
    
    @Schema(description = "Estado actual del alumno", example = "ACTIVO", allowableValues = {"ACTIVO", "INACTIVO"})
    EstadoAlumno estado,
    
    @Schema(description = "Edad del alumno en años", example = "25")
    Integer edad
) {}
