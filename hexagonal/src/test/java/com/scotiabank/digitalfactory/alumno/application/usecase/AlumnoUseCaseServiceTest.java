package com.banco.hexagonal.alumno.application.usecase;

import com.banco.hexagonal.alumno.application.command.CrearAlumnoCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.banco.hexagonal.alumno.application.port.out.AlumnoEventPublisherPort;
import com.banco.hexagonal.alumno.application.port.out.AlumnoRepositoryPort;
import com.banco.hexagonal.alumno.domain.exception.AlumnoYaExisteException;
import com.banco.hexagonal.alumno.domain.model.Alumno;
import com.banco.hexagonal.alumno.domain.model.EstadoAlumno;
import com.banco.hexagonal.alumno.domain.service.AlumnoDomainService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AlumnoUseCaseServiceTest {
    
    @Mock
    private AlumnoRepositoryPort alumnoRepositoryPort;
    
    @Mock
    private AlumnoEventPublisherPort eventPublisherPort;
    
    @Mock
    private AlumnoDomainService alumnoDomainService;
    
    private AlumnoUseCaseServiceImpl alumnoUseCaseService;
    
    @BeforeEach
    void setUp() {
        alumnoUseCaseService = new AlumnoUseCaseServiceImpl(
            alumnoRepositoryPort,
            eventPublisherPort,
            alumnoDomainService
        );
    }
    
    @Test
    @DisplayName("Debe crear un alumno exitosamente cuando no existe")
    void debeCrearAlumnoExitosamenteCuandoNoExiste() {
        // Preparación
        CrearAlumnoCommand command = new CrearAlumnoCommand(1L, "Juan", "Pérez", EstadoAlumno.ACTIVO, 25);
        Alumno alumnoEsperado = new Alumno(1L, "Juan", "Pérez", EstadoAlumno.ACTIVO, 25);
        
        when(alumnoRepositoryPort.existePorId(1L)).thenReturn(Mono.just(false));
        when(alumnoDomainService.puedeSerRegistrado(any(Alumno.class))).thenReturn(true);
        when(alumnoRepositoryPort.guardar(any(Alumno.class))).thenReturn(Mono.just(alumnoEsperado));
        when(eventPublisherPort.publicarAlumnoCreadoEvent(any(Alumno.class))).thenReturn(Mono.empty());
        
        // Acción y Verificación
        StepVerifier.create(alumnoUseCaseService.crearAlumno(command))
                .verifyComplete();
        
        // Verificar interacciones
        verify(alumnoRepositoryPort).existePorId(1L);
        verify(alumnoDomainService).puedeSerRegistrado(any(Alumno.class));
        verify(alumnoRepositoryPort).guardar(any(Alumno.class));
        verify(eventPublisherPort).publicarAlumnoCreadoEvent(any(Alumno.class));
    }
    
    @Test
    @DisplayName("Debe lanzar excepción cuando el alumno ya existe")
    void debeLanzarExcepcionCuandoAlumnoYaExiste() {
        // Preparación
        CrearAlumnoCommand command = new CrearAlumnoCommand(1L, "Juan", "Pérez", EstadoAlumno.ACTIVO, 25);
        when(alumnoRepositoryPort.existePorId(1L)).thenReturn(Mono.just(true));
        
        // Acción y Verificación
        StepVerifier.create(alumnoUseCaseService.crearAlumno(command))
                .expectError(AlumnoYaExisteException.class)
                .verify();
        
        // Verificar interacciones
        verify(alumnoRepositoryPort).existePorId(1L);
        verifyNoInteractions(alumnoDomainService);
        verifyNoMoreInteractions(alumnoRepositoryPort);
        verifyNoInteractions(eventPublisherPort);
    }
    
    @Test
    @DisplayName("Debe lanzar excepción cuando el alumno no cumple reglas de negocio")
    void debeLanzarExcepcionCuandoAlumnoNoCumpleReglasDeNegocio() {
        // Preparación
        CrearAlumnoCommand command = new CrearAlumnoCommand(1L, "Juan", "Pérez", EstadoAlumno.ACTIVO, 25);
        when(alumnoRepositoryPort.existePorId(1L)).thenReturn(Mono.just(false));
        when(alumnoDomainService.puedeSerRegistrado(any(Alumno.class))).thenReturn(false);
        
        // Acción y Verificación
        StepVerifier.create(alumnoUseCaseService.crearAlumno(command))
                .expectError(IllegalArgumentException.class)
                .verify();
        
        // Verificar interacciones
        verify(alumnoRepositoryPort).existePorId(1L);
        verify(alumnoDomainService).puedeSerRegistrado(any(Alumno.class));
        verify(alumnoRepositoryPort, never()).guardar(any(Alumno.class));
        verifyNoInteractions(eventPublisherPort);
    }

    @Test
    @DisplayName("Debe obtener alumnos activos exitosamente")
    void debeObtenerAlumnosActivosExitosamente() {
        // Preparación
        Alumno alumno1 = new Alumno(1L, "Juan", "Pérez", EstadoAlumno.ACTIVO, 25);
        Alumno alumno2 = new Alumno(2L, "Ana", "García", EstadoAlumno.ACTIVO, 22);
        
        when(alumnoRepositoryPort.buscarPorEstado(EstadoAlumno.ACTIVO))
                .thenReturn(Flux.just(alumno1, alumno2));
        
        // Acción y Verificación
        StepVerifier.create(alumnoUseCaseService.obtenerAlumnosActivos())
                .expectNextMatches(dto -> dto.id().equals(1L) && dto.nombre().equals("Juan"))
                .expectNextMatches(dto -> dto.id().equals(2L) && dto.nombre().equals("Ana"))
                .verifyComplete();
        
        // Verificar interacciones
        verify(alumnoRepositoryPort).buscarPorEstado(EstadoAlumno.ACTIVO);
    }
    
}