package com.banco.hexagonal.alumno.adapter.inbound.rest.dto;

import com.banco.hexagonal.alumno.domain.model.EstadoAlumno;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;


@Schema(description = "Datos requeridos para crear un nuevo alumno")
public record AlumnoRestRequestDto(
    
    @Schema(description = "Identificador único del alumno", example = "1", minimum = "1")
    @NotNull(message = "El ID no puede ser nulo")
    @Positive(message = "El ID debe ser un número positivo")
    Long id,
    
    @Schema(description = "Nombre del alumno", example = "Juan", minLength = 2, maxLength = 50)
    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
    String nombre,
    
    @Schema(description = "Apellido del alumno", example = "Pérez", minLength = 2, maxLength = 50)
    @NotBlank(message = "El apellido no puede estar vacío")
    @Size(min = 2, max = 50, message = "El apellido debe tener entre 2 y 50 caracteres")
    String apellido,
    
    @Schema(description = "Estado del alumno en el sistema", example = "ACTIVO", allowableValues = {"ACTIVO", "INACTIVO"})
    @NotNull(message = "El estado no puede ser nulo")
    EstadoAlumno estado,
    
    @Schema(description = "Edad del alumno en años", example = "25", minimum = "1")
    @NotNull(message = "La edad no puede ser nula")
    @Positive(message = "La edad debe ser un número positivo")
    Integer edad
) {}