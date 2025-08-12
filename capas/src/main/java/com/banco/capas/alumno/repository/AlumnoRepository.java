package com.banco.capas.alumno.repository;

import com.banco.capas.alumno.model.AlumnoEntity;
import com.banco.capas.alumno.model.EstadoAlumno;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AlumnoRepository {
    
   
    Mono<AlumnoEntity> save(AlumnoEntity alumno);
    
    Flux<AlumnoEntity> findByEstado(EstadoAlumno estado);
    
    Mono<Boolean> existsById(Long id);
}
