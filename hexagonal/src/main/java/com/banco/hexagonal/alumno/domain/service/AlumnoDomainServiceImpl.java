package com.banco.hexagonal.alumno.domain.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.banco.hexagonal.alumno.domain.model.Alumno;
import com.banco.hexagonal.alumno.domain.model.EstadoAlumno;

import java.util.List;


@Slf4j
@Service
public class AlumnoDomainServiceImpl implements AlumnoDomainService {
    
    @Override
    public boolean puedeSerRegistrado(Alumno alumno) {

        if (alumno == null) {
            return false;
        }

        return true;
    }

    @Override
    public boolean puedeCambiarEstado(Alumno alumno, EstadoAlumno nuevoEstado) {
        if (alumno == null || nuevoEstado == null) {
            return false;
        }
        
        // Reglas de negocio para cambio de estado
        // Por ejemplo: no se puede cambiar de INACTIVO a ACTIVO si el alumno es menor de edad
        if (alumno.getEstado() == EstadoAlumno.INACTIVO && 
            nuevoEstado == EstadoAlumno.ACTIVO && 
            !alumno.esMayorDeEdad()) {
            return false;
        }
        
        return true;
    }
}