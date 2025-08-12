package com.banco.hexagonal.alumno.application.usecase;

import com.banco.hexagonal.alumno.application.command.CrearAlumnoCommand;
import com.banco.hexagonal.alumno.application.dto.AppAlumnoResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.banco.hexagonal.alumno.application.port.in.CrearAlumnoUseCase;
import com.banco.hexagonal.alumno.application.port.in.ObtenerAlumnosActivosUseCase;
import com.banco.hexagonal.alumno.application.port.out.AlumnoEventPublisherPort;
import com.banco.hexagonal.alumno.application.port.out.AlumnoRepositoryPort;
import com.banco.hexagonal.alumno.domain.exception.AlumnoYaExisteException;
import com.banco.hexagonal.alumno.domain.model.Alumno;
import com.banco.hexagonal.alumno.domain.model.EstadoAlumno;
import com.banco.hexagonal.alumno.domain.service.AlumnoDomainService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class AlumnoUseCaseServiceImpl implements CrearAlumnoUseCase, ObtenerAlumnosActivosUseCase {
    
    private final AlumnoRepositoryPort alumnoRepositoryPort;
    private final AlumnoEventPublisherPort eventPublisherPort;
    private final AlumnoDomainService alumnoDomainService;
    
    @Override
    public Mono<Void> crearAlumno(CrearAlumnoCommand command) {
        log.info("Iniciando caso de uso para crear alumno con ID: {}", command.id());
        
        // Validar el comando
        if (!command.esValido()) {
            return Mono.error(new IllegalArgumentException("Datos de entrada inválidos para crear alumno"));
        }
        
        return alumnoRepositoryPort.existePorId(command.id())
                .flatMap(existe -> {
                    if (existe) {
                        log.warn("Intento de crear alumno con ID duplicado: {}", command.id());
                        return Mono.error(new AlumnoYaExisteException(command.id()));
                    }
                    
                    // Crear entidad de dominio
                    Alumno alumno = new Alumno(command.id(), command.nombre(), command.apellido(), command.estado(), command.edad());
                    
                    // Validar reglas de negocio
                    if (!alumnoDomainService.puedeSerRegistrado(alumno)) {
                        return Mono.error(new IllegalArgumentException("El alumno no cumple con las reglas de registro"));
                    }
                    
                    // Guardar en repositorio
                    return alumnoRepositoryPort.guardar(alumno)
                            .flatMap(alumnoGuardado -> {
                                log.info("Alumno creado exitosamente: {}", alumnoGuardado.getId());
                                
                                // Publicar evento de dominio
                                return eventPublisherPort.publicarAlumnoCreadoEvent(alumnoGuardado);
                            })
                            .doOnSuccess(unused -> log.info("Caso de uso crear alumno completado para ID: {}", command.id()))
                            .doOnError(error -> log.error("Error en caso de uso crear alumno para ID: {}", command.id(), error));
                });
    }
    
    @Override
    public Flux<AppAlumnoResponseDto> obtenerAlumnosActivos() {
        log.info("Iniciando caso de uso para obtener alumnos activos");
        
        return alumnoRepositoryPort.buscarPorEstado(EstadoAlumno.ACTIVO)
                .map(alumno -> new AppAlumnoResponseDto(
                    alumno.getId(),
                    alumno.getNombre(),
                    alumno.getApellido(),
                    alumno.getEstado(),
                    alumno.getEdad(),
                    alumno.obtenerNombreCompleto(),
                    alumno.esMayorDeEdad(),
                    alumno.estaActivo()
                ))
                .doOnComplete(() -> log.info("Caso de uso obtener alumnos activos completado"))
                .doOnError(error -> log.error("Error en caso de uso obtener alumnos activos", error));
    }
}