package com.banco.hexagonal.alumno.adapter.outbound.persistence.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import com.banco.hexagonal.alumno.domain.model.EstadoAlumno;


@Table("alumnos")
public class AlumnoEntity {
    
    @Id
    private Long id;
    
    @Column("nombre")
    private String nombre;
    
    @Column("apellido")
    private String apellido;
    
    @Column("estado")
    private EstadoAlumno estado;
    
    @Column("edad")
    private Integer edad;
    
    public AlumnoEntity() {}

    public AlumnoEntity(Long id, String nombre, String apellido, EstadoAlumno estado, Integer edad) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.estado = estado;
        this.edad = edad;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    
    public EstadoAlumno getEstado() { return estado; }
    public void setEstado(EstadoAlumno estado) { this.estado = estado; }
    
    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }
}