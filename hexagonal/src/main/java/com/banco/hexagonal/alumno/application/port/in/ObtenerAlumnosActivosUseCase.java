package com.banco.hexagonal.alumno.application.port.in;

import com.banco.hexagonal.alumno.application.dto.AppAlumnoResponseDto;

import reactor.core.publisher.Flux;

public interface ObtenerAlumnosActivosUseCase {

    Flux<AppAlumnoResponseDto> obtenerAlumnosActivos();
}