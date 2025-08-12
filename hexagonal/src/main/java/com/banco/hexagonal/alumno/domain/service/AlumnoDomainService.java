package com.banco.hexagonal.alumno.domain.service;

import java.util.List;

import com.banco.hexagonal.alumno.domain.model.Alumno;
import com.banco.hexagonal.alumno.domain.model.EstadoAlumno;


public interface AlumnoDomainService {
    

    boolean puedeSerRegistrado(Alumno alumno);
    

    boolean puedeCambiarEstado(Alumno alumno, EstadoAlumno nuevoEstado);
}