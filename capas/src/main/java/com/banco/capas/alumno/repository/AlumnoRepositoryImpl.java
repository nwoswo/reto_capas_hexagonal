package com.banco.capas.alumno.repository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import com.banco.capas.alumno.model.AlumnoEntity;
import com.banco.capas.alumno.model.EstadoAlumno;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Repository
public class AlumnoRepositoryImpl implements AlumnoRepository {
    
    private final ConcurrentHashMap<Long, AlumnoEntity> alumnos = new ConcurrentHashMap<>();
    
    @Override
    public Mono<AlumnoEntity> save(AlumnoEntity alumno) {
        log.debug("Guardando alumno con ID: {}", alumno.getId());
        return Mono.fromCallable(() -> {
            alumnos.put(alumno.getId(), alumno);
            return alumno;
        });
    }
    
    @Override
    public Flux<AlumnoEntity> findByEstado(EstadoAlumno estado) {
        log.debug("Buscando alumnos con estado: {}", estado);
        return Flux.fromIterable(alumnos.values())
                .filter(alumno -> alumno.getEstado() == estado);
    }
    
    @Override
    public Mono<Boolean> existsById(Long id) {
        log.debug("Verificando existencia de alumno con ID: {}", id);
        return Mono.fromCallable(() -> alumnos.containsKey(id));
    }
}
