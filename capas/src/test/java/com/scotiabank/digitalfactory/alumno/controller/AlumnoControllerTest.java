package com.banco.digitalfactory.alumno.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.reactive.server.WebTestClient;

import com.banco.capas.alumno.dto.AlumnoRequestDto;
import com.banco.capas.alumno.dto.AlumnoResponseDto;
import com.banco.capas.alumno.exception.AlumnoYaExisteException;
import com.banco.capas.alumno.model.EstadoAlumno;
import com.banco.capas.alumno.service.AlumnoService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class AlumnoControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private AlumnoService alumnoService;

    @Test
    void deberiaCrearAlumnoExitosamente() {
        // Dado
        AlumnoRequestDto request = new AlumnoRequestDto(
                1L,
                "Juan",
                "Pérez",
                EstadoAlumno.ACTIVO,
                25
        );

        when(alumnoService.crearAlumno(any(AlumnoRequestDto.class)))
                .thenReturn(Mono.empty());

        // Cuando & Entonces
        webTestClient.post()
                .uri("/api/alumnos")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody().isEmpty();
    }

    @Test
    void deberiaRetornarConflictoCuandoAlumnoYaExiste() {
        // Given
        AlumnoRequestDto request = new AlumnoRequestDto(
                1L,
                "Juan",
                "Pérez",
                EstadoAlumno.ACTIVO,
                25
        );

        when(alumnoService.crearAlumno(any(AlumnoRequestDto.class)))
                .thenReturn(Mono.error(new AlumnoYaExisteException(1L)));

        // Cuando & Entonces
        webTestClient.post()
                .uri("/api/alumnos")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isEqualTo(409)
                .expectBody()
                .jsonPath("$.error").isEqualTo("ALUMNO_YA_EXISTE")
                .jsonPath("$.message").isEqualTo("Ya existe un alumno con el ID: 1");
    }

    @Test
    void deberiaRetornarBadRequestCuandoDatosInvalidos() {
        // Dado - Request con datos inválidos
        String invalidRequest = """
                {
                    "id": -1,
                    "nombre": "",
                    "apellido": "P",
                    "estado": "ACTIVO",
                    "edad": -5
                }
                """;

        // Cuando & Entonces
        webTestClient.post()
                .uri("/api/alumnos")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(invalidRequest)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.error").isEqualTo("VALIDATION_ERROR");
    }

}
