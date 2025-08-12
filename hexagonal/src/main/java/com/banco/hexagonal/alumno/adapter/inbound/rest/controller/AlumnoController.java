package com.banco.hexagonal.alumno.adapter.inbound.rest.controller;

import com.banco.hexagonal.alumno.adapter.outbound.mapper.AlumnoOutboundMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.banco.hexagonal.alumno.adapter.inbound.rest.dto.AlumnoRestRequestDto;
import com.banco.hexagonal.alumno.adapter.inbound.rest.dto.AlumnoRestResponseDto;
import com.banco.hexagonal.alumno.adapter.inbound.mapper.AlumnoInboundMapper;
import com.banco.hexagonal.alumno.adapter.inbound.rest.spec.AlumnoControllerSpec;
import com.banco.hexagonal.alumno.application.command.CrearAlumnoCommand;
import com.banco.hexagonal.alumno.application.port.in.CrearAlumnoUseCase;
import com.banco.hexagonal.alumno.application.port.in.ObtenerAlumnosActivosUseCase;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import jakarta.validation.Valid;


@Slf4j
@RestController
@RequestMapping("/api/alumnos")
@RequiredArgsConstructor
@Validated
public class AlumnoController implements AlumnoControllerSpec {
    
    private final CrearAlumnoUseCase crearAlumnoUseCase;
    private final ObtenerAlumnosActivosUseCase obtenerAlumnosActivosUseCase;
    private final AlumnoInboundMapper alumnoInboundMapper;
    private final AlumnoOutboundMapper alumnoOutboundMapper;

    
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @Override
    public Mono<Void> crearAlumno(@Valid @RequestBody AlumnoRestRequestDto alumnoRequest) {
        log.info("REST - Solicitud para crear alumno con ID: {}", alumnoRequest.id());
        
        CrearAlumnoCommand command = alumnoInboundMapper.toCrearAlumnoCommand(alumnoRequest);
        
        return crearAlumnoUseCase.crearAlumno(command)
                .doOnSuccess(unused -> log.info("REST - Alumno creado exitosamente con ID: {}", alumnoRequest.id()))
                .doOnError(error -> log.error("REST - Error al crear alumno con ID: {}", alumnoRequest.id(), error));
    }
    
    @GetMapping(value = "/activos", produces = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public Flux<AlumnoRestResponseDto> obtenerAlumnosActivos() {
        log.info("REST - Solicitud para obtener alumnos activos");
        
        return obtenerAlumnosActivosUseCase.obtenerAlumnosActivos()
                .map(alumnoOutboundMapper::toRestResponseDto)
                .doOnComplete(() -> log.info("REST - Consulta de alumnos activos completada"))
                .doOnError(error -> log.error("REST - Error al obtener alumnos activos", error));
    }
}