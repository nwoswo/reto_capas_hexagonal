package com.banco.hexagonal.alumno.application.port.in;

import com.banco.hexagonal.alumno.application.command.CrearAlumnoCommand;

import reactor.core.publisher.Mono;


public interface CrearAlumnoUseCase {

    Mono<Void> crearAlumno(CrearAlumnoCommand command);
}