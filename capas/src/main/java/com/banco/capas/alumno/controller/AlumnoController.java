package com.banco.capas.alumno.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.banco.capas.alumno.controller.spec.AlumnoControllerSpec;
import com.banco.capas.alumno.dto.AlumnoRequestDto;
import com.banco.capas.alumno.dto.AlumnoResponseDto;
import com.banco.capas.alumno.service.AlumnoService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import jakarta.validation.Valid;

@Slf4j
@RestController
@RequestMapping("/api/alumnos")
@RequiredArgsConstructor
@Validated
public class AlumnoController implements AlumnoControllerSpec {
    
    private final AlumnoService alumnoService;
    
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @Override
    public Mono<Void> crearAlumno(@Valid @RequestBody AlumnoRequestDto alumnoRequest) {
        log.info("Solicitud para crear alumno con ID: {}", alumnoRequest.id());
        return alumnoService.crearAlumno(alumnoRequest);
    }
    
    @GetMapping(value = "/activos", produces = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public Flux<AlumnoResponseDto> obtenerAlumnosActivos() {
        log.info("Solicitud para obtener alumnos activos");
        return alumnoService.obtenerAlumnosActivos();
    }
}
