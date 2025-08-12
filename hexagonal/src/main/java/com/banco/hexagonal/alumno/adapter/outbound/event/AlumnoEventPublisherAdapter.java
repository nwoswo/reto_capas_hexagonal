package com.banco.hexagonal.alumno.adapter.outbound.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import com.banco.hexagonal.alumno.application.port.out.AlumnoEventPublisherPort;
import com.banco.hexagonal.alumno.domain.model.Alumno;

import reactor.core.publisher.Mono;


@Slf4j
@Component
public class AlumnoEventPublisherAdapter implements AlumnoEventPublisherPort {
    
    @Override
    public Mono<Void> publicarAlumnoCreadoEvent(Alumno alumno) {
        log.info("EVENT - Publicando evento AlumnoCreadoEvent para alumno ID: {}", alumno.getId());
        
        return Mono.fromRunnable(() -> {
 
            AlumnoCreadoEvent event = new AlumnoCreadoEvent(
                alumno.getId(),
                alumno.getNombre(),
                alumno.getApellido(),
                alumno.getEstado().name(),
                alumno.getEdad(),
                System.currentTimeMillis()
            );
            
            log.info("EVENT - Evento AlumnoCreadoEvent publicado: {}", event);

        })
        .then()
        .doOnError(error -> log.error("EVENT - Error al publicar AlumnoCreadoEvent para alumno ID: {}", alumno.getId(), error));
    }
    
    public Mono<Void> publicarAlumnoActualizadoEvent(Alumno alumno) {
        log.info("EVENT - Publicando evento AlumnoActualizadoEvent para alumno ID: {}", alumno.getId());
        
        return Mono.fromRunnable(() -> {
            AlumnoActualizadoEvent event = new AlumnoActualizadoEvent(
                alumno.getId(),
                alumno.getNombre(),
                alumno.getApellido(),
                alumno.getEstado().name(),
                alumno.getEdad(),
                System.currentTimeMillis()
            );
            
            log.info("EVENT - Evento AlumnoActualizadoEvent publicado: {}", event);
        })
        .then()
        .doOnError(error -> log.error("EVENT - Error al publicar AlumnoActualizadoEvent para alumno ID: {}", alumno.getId(), error));
    }
    

    public record AlumnoCreadoEvent(
        Long alumnoId,
        String nombre,
        String apellido,
        String estado,
        Integer edad,
        Long timestamp
    ) {}

    public record AlumnoActualizadoEvent(
        Long alumnoId,
        String nombre,
        String apellido,
        String estado,
        Integer edad,
        Long timestamp
    ) {}
}