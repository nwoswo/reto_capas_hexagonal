package com.banco.hexagonal.alumno.adapter.outbound.memory;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import com.banco.hexagonal.alumno.application.port.out.AlumnoRepositoryPort;
import com.banco.hexagonal.alumno.domain.model.Alumno;
import com.banco.hexagonal.alumno.domain.model.EstadoAlumno;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.concurrent.ConcurrentHashMap;


@Slf4j
@Repository
@ConditionalOnProperty(name = "alumno.repository.type", havingValue = "memory", matchIfMissing = true)
public class AlumnoMemoryRepositoryAdapter implements AlumnoRepositoryPort {
    
    private final ConcurrentHashMap<Long, Alumno> alumnos = new ConcurrentHashMap<>();
    
    @Override
    public Mono<Alumno> guardar(Alumno alumno) {
        log.debug("MEMORY - Guardando alumno con ID: {}", alumno.getId());
        return Mono.fromCallable(() -> {
            alumnos.put(alumno.getId(), alumno);
            log.info("MEMORY - Alumno guardado exitosamente: {}", alumno.getId());
            return alumno;
        });
    }
    
    @Override
    public Flux<Alumno> buscarPorEstado(EstadoAlumno estado) {
        log.debug("MEMORY - Buscando alumnos con estado: {}", estado);
        return Flux.fromIterable(alumnos.values())
                .filter(alumno -> alumno.getEstado() == estado)
                .doOnComplete(() -> log.debug("MEMORY - Búsqueda por estado completada: {}", estado));
    }
    
    @Override
    public Mono<Boolean> existePorId(Long id) {
        log.debug("MEMORY - Verificando existencia de alumno con ID: {}", id);
        return Mono.fromCallable(() -> {
            boolean existe = alumnos.containsKey(id);
            log.debug("MEMORY - Alumno con ID {} existe: {}", id, existe);
            return existe;
        });
    }
    
    @Override
    public Mono<Alumno> buscarPorId(Long id) {
        log.debug("MEMORY - Buscando alumno con ID: {}", id);
        return Mono.fromCallable(() -> {
            Alumno alumno = alumnos.get(id);
            if (alumno != null) {
                log.debug("MEMORY - Alumno encontrado: {}", alumno.getId());
            } else {
                log.debug("MEMORY - Alumno no encontrado con ID: {}", id);
            }
            return alumno;
        });
    }

}