package com.banco.hexagonal.alumno.adapter.inbound.rest.controller;

import com.banco.hexagonal.alumno.application.command.CrearAlumnoCommand;
import com.banco.hexagonal.alumno.application.dto.AppAlumnoResponseDto;
import com.banco.hexagonal.alumno.adapter.inbound.mapper.AlumnoInboundMapper;
import com.banco.hexagonal.alumno.adapter.inbound.mapper.AlumnoInboundMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.banco.hexagonal.alumno.adapter.inbound.rest.dto.AlumnoRestRequestDto;
import com.banco.hexagonal.alumno.application.port.in.CrearAlumnoUseCase;
import com.banco.hexagonal.alumno.application.port.in.ObtenerAlumnosActivosUseCase;
import com.banco.hexagonal.alumno.domain.exception.AlumnoYaExisteException;
import com.banco.hexagonal.alumno.domain.model.EstadoAlumno;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class AlumnoControllerTest {
    
    @Mock
    private CrearAlumnoUseCase crearAlumnoUseCase;
    
    @Mock
    private ObtenerAlumnosActivosUseCase obtenerAlumnosActivosUseCase;
    
    @Mock
    private AlumnoInboundMapper alumnoInboundMapper;
    
    @Mock
    private AlumnoInboundMapper alumnoOutboundMapper;
    
    private AlumnoController alumnoController;
    
    @BeforeEach
    void setUp() {
        alumnoController = new AlumnoController(
            crearAlumnoUseCase,
            obtenerAlumnosActivosUseCase,
            alumnoInboundMapper,
            alumnoOutboundMapper
        );
    }
    
    @Test
    @DisplayName("Debe crear un alumno exitosamente")
    void debeCrearAlumnoExitosamente() {
        // Dado
        AlumnoRestRequestDto requestDto = new AlumnoRestRequestDto(
            1L, "Juan", "Pérez", EstadoAlumno.ACTIVO, 25
        );
        CrearAlumnoCommand command = new CrearAlumnoCommand(
            1L, "Juan", "Pérez", EstadoAlumno.ACTIVO, 25
        );
        
        // Mock del mapper y caso de uso
        when(alumnoInboundMapper.toCrearAlumnoCommand(requestDto)).thenReturn(command);
        when(crearAlumnoUseCase.crearAlumno(command)).thenReturn(Mono.empty());
        
        // Acción y Verificación
        StepVerifier.create(alumnoController.crearAlumno(requestDto))
                .verifyComplete();
        
        // Verificar interacciones
        verify(alumnoInboundMapper).toCrearAlumnoCommand(requestDto);
        verify(crearAlumnoUseCase).crearAlumno(command);
    }
    
    @Test
    @DisplayName("Debe propagar excepción cuando alumno ya existe")
    void debePropagarExcepcionCuandoAlumnoYaExiste() {
        // Preparación
        AlumnoRestRequestDto requestDto = new AlumnoRestRequestDto(
            1L, "Juan", "Pérez", EstadoAlumno.ACTIVO, 25
        );
        CrearAlumnoCommand command = new CrearAlumnoCommand(
            1L, "Juan", "Pérez", EstadoAlumno.ACTIVO, 25
        );
        
        when(alumnoInboundMapper.toCrearAlumnoCommand(requestDto)).thenReturn(command);
        when(crearAlumnoUseCase.crearAlumno(command))
                .thenReturn(Mono.error(new AlumnoYaExisteException(1L)));
        
        // Acción y Verificación
        StepVerifier.create(alumnoController.crearAlumno(requestDto))
                .expectError(AlumnoYaExisteException.class)
                .verify();
        
        // Verificar interacciones
        verify(alumnoInboundMapper).toCrearAlumnoCommand(requestDto);
        verify(crearAlumnoUseCase).crearAlumno(command);
    }

    @Test
    @DisplayName("Debe obtener alumnos activos exitosamente")
    void debeObtenerAlumnosActivosExitosamente() {
        // Preparación
        AppAlumnoResponseDto alumnoResponse = new AppAlumnoResponseDto(
            1L, "Juan", "Pérez", EstadoAlumno.ACTIVO, 25, 
            "Juan Pérez", true, true
        );
        
        when(obtenerAlumnosActivosUseCase.obtenerAlumnosActivos())
                .thenReturn(Flux.just(alumnoResponse));
        
        // Acción y Verificación
        StepVerifier.create(alumnoController.obtenerAlumnosActivos())
                .expectNextMatches(response -> 
                    response.id().equals(1L) && 
                    response.nombre().equals("Juan"))
                .verifyComplete();
        
        // Verificar interacciones
        verify(obtenerAlumnosActivosUseCase).obtenerAlumnosActivos();
        verify(alumnoOutboundMapper).toRestResponseDto(alumnoResponse);
    }

}