package com.banco.hexagonal.alumno.domain.model;

import lombok.Getter;

import java.util.Objects;

@Getter
public class Alumno {
    
    private final Long id;
    private final String nombre;
    private final String apellido;
    private final EstadoAlumno estado;
    private final Integer edad;
    
    public Alumno(Long id, String nombre, String apellido, EstadoAlumno estado, Integer edad) {
        validateBusinessRules(id, nombre, apellido, estado, edad);
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.estado = estado;
        this.edad = edad;
    }
    
    private void validateBusinessRules(Long id, String nombre, String apellido, EstadoAlumno estado, Integer edad) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El ID debe ser un número positivo");
        }
        
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        
        
        if (apellido == null || apellido.trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido no puede estar vacío");
        }
        
    }
    
 
    public boolean estaActivo() {
        return EstadoAlumno.ACTIVO.equals(this.estado);
    }
    
 
    public String obtenerNombreCompleto() {
        return this.nombre + " " + this.apellido;
    }
    
    public boolean esMayorDeEdad() {
        return this.edad >= 18;
    }
    
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Alumno alumno = (Alumno) o;
        return Objects.equals(id, alumno.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Alumno{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", estado=" + estado +
                ", edad=" + edad +
                '}';
    }
}