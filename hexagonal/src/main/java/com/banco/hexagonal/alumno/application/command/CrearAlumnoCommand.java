package com.banco.hexagonal.alumno.application.command;

import com.banco.hexagonal.alumno.domain.model.EstadoAlumno;

public record CrearAlumnoCommand(
    Long id,
    String nombre,
    String apellido,
    EstadoAlumno estado,
    Integer edad
) {

    public boolean esValido() {
        return id != null && 
               nombre != null && !nombre.trim().isEmpty() &&
               apellido != null && !apellido.trim().isEmpty() &&
               estado != null &&
               edad != null && edad > 0;
    }
}
