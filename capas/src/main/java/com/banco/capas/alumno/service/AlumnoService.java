package com.banco.capas.alumno.service;

import com.banco.capas.alumno.dto.AlumnoRequestDto;
import com.banco.capas.alumno.dto.AlumnoResponseDto;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AlumnoService {
    
   
    Mono<Void> crearAlumno(AlumnoRequestDto alumnoRequest);

    Flux<AlumnoResponseDto> obtenerAlumnosActivos();
}
