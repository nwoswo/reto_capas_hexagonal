package com.banco.hexagonal.alumno.application.dto;

import com.banco.hexagonal.alumno.domain.model.EstadoAlumno;


public record AppAlumnoResponseDto(
    Long id,
    String nombre,
    String apellido,
    EstadoAlumno estado,
    Integer edad,
    String nombreCompleto,
    boolean esMayorDeEdad,
    boolean estaActivo
) {}