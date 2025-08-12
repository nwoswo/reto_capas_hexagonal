package com.banco.hexagonal.alumno.adapter.outbound.persistence.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.banco.hexagonal.alumno.adapter.outbound.persistence.entity.AlumnoEntity;
import com.banco.hexagonal.alumno.domain.model.EstadoAlumno;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Repository
public interface AlumnoR2dbcRepository extends ReactiveCrudRepository<AlumnoEntity, Long> {

    Flux<AlumnoEntity> findByEstado(EstadoAlumno estado);
}