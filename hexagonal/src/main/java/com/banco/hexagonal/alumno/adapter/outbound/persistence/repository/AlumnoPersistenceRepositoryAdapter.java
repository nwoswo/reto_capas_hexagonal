package com.banco.hexagonal.alumno.adapter.outbound.persistence.repository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import com.banco.hexagonal.alumno.adapter.outbound.persistence.mapper.AlumnoPersistenceMapper;
import com.banco.hexagonal.alumno.application.port.out.AlumnoRepositoryPort;
import com.banco.hexagonal.alumno.domain.model.Alumno;
import com.banco.hexagonal.alumno.domain.model.EstadoAlumno;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Repository
@RequiredArgsConstructor
@ConditionalOnProperty(name = "alumno.repository.type", havingValue = "persistence")
public class AlumnoPersistenceRepositoryAdapter implements AlumnoRepositoryPort {

    private final AlumnoR2dbcRepository r2dbcRepository;
    private final AlumnoPersistenceMapper persistenceMapper;

    @Override
    public Mono<Alumno> guardar(Alumno alumno) {
        if (alumno == null) {
            return Mono.error(new IllegalArgumentException("El alumno no puede ser nulo"));
        }

        log.debug("R2DBC - Guardando alumno con ID: {}", alumno.getId());

        return Mono.just(alumno)
                .map(persistenceMapper::toEntity)
                .flatMap(r2dbcRepository::save)
                .map(persistenceMapper::toDomain)
                .doOnSuccess(savedAlumno -> log.info("R2DBC - Alumno guardado exitosamente: {}", savedAlumno.getId()))
                .onErrorMap(e -> {
                    log.error("Error al guardar el alumno con ID: {}", alumno.getId(), e);
                    return new RuntimeException("Error al guardar el alumno", e);
                });
    }


    @Override
    public Flux<Alumno> buscarPorEstado(EstadoAlumno estado) {
        if (estado == null) {
            return Flux.error(new IllegalArgumentException("El estado no puede ser nulo"));
        }

        log.debug("R2DBC - Buscando alumnos con estado: {}", estado);

        return r2dbcRepository.findByEstado(estado)
                .map(persistenceMapper::toDomain)
                .doOnComplete(() -> log.debug("R2DBC - Búsqueda por estado completada: {}", estado))
                .onErrorMap(e -> {
                    log.error("Error al buscar alumnos con estado: {}", estado, e);
                    return new RuntimeException("Error al buscar alumnos por estado", e);
                });
    }


    @Override
    public Mono<Boolean> existePorId(Long id) {
        if (id == null) {
            return Mono.error(new IllegalArgumentException("El ID no puede ser nulo"));
        }

        log.debug("R2DBC - Verificando existencia de alumno con ID: {}", id);

        return r2dbcRepository.existsById(id)
                .doOnSuccess(existe -> log.debug("R2DBC - Alumno con ID {} existe: {}", id, existe))
                .onErrorMap(e -> {
                    log.error("Error al verificar existencia de alumno con ID: {}", id, e);
                    return new RuntimeException("Error al verificar existencia del alumno", e);
                });
    }
    
    @Override
    public Mono<Alumno> buscarPorId(Long id) {
        if (id == null) {
            return Mono.error(new IllegalArgumentException("El ID no puede ser nulo"));
        }

        log.debug("R2DBC - Buscando alumno con ID: {}", id);

        return r2dbcRepository.findById(id)
                .map(persistenceMapper::toDomain)
                .doOnSuccess(alumno -> {
                    if (alumno != null) {
                        log.debug("R2DBC - Alumno encontrado: {}", alumno.getId());
                    } else {
                        log.debug("R2DBC - Alumno no encontrado con ID: {}", id);
                    }
                })
                .onErrorMap(e -> {
                    log.error("Error al buscar alumno con ID: {}", id, e);
                    return new RuntimeException("Error al buscar el alumno", e);
                });
    }
}