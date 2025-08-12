package com.banco.digitalfactory.alumno.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.banco.capas.alumno.model.AlumnoEntity;
import com.banco.capas.alumno.model.EstadoAlumno;

import reactor.test.StepVerifier;

import static org.assertj.core.api.Assertions.assertThat;

class AlumnoRepositoryImplTest {

    private AlumnoRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        repository = new AlumnoRepositoryImpl();
    }

    @Test
    void deberiaGuardarAlumno() {
        // Dado
        AlumnoEntity alumno = AlumnoEntity.builder()
                .id(1L)
                .nombre("Juan")
                .apellido("Pérez")
                .estado(EstadoAlumno.ACTIVO)
                .edad(25)
                .build();

        // Cuando & Entonces
        StepVerifier.create(repository.save(alumno))
                .expectNext(alumno)
                .verifyComplete();
    }

    @Test
    void deberiaEncontrarAlumnosPorEstado() {
        // Dado
        AlumnoEntity alumnoActivo = AlumnoEntity.builder()
                .id(1L)
                .nombre("Juan")
                .apellido("Pérez")
                .estado(EstadoAlumno.ACTIVO)
                .edad(25)
                .build();

        AlumnoEntity alumnoInactivo = AlumnoEntity.builder()
                .id(2L)
                .nombre("María")
                .apellido("García")
                .estado(EstadoAlumno.INACTIVO)
                .edad(23)
                .build();

        // Cuando & Entonces
        StepVerifier.create(repository.save(alumnoActivo))
                .expectNext(alumnoActivo)
                .verifyComplete();

        StepVerifier.create(repository.save(alumnoInactivo))
                .expectNext(alumnoInactivo)
                .verifyComplete();

        StepVerifier.create(repository.findByEstado(EstadoAlumno.ACTIVO))
                .expectNext(alumnoActivo)
                .verifyComplete();
    }

}
