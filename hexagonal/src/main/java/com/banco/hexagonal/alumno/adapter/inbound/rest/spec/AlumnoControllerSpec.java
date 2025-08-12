package com.banco.hexagonal.alumno.adapter.inbound.rest.spec;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;

import com.banco.hexagonal.alumno.adapter.inbound.rest.dto.AlumnoRestRequestDto;
import com.banco.hexagonal.alumno.adapter.inbound.rest.dto.AlumnoRestResponseDto;
import com.banco.hexagonal.alumno.adapter.inbound.rest.dto.ErrorResponse;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Tag(
    name = "Alumnos", 
    description = "API para gestión de alumnos en el sistema banco Digital Factory - Arquitectura Hexagonal"
)
public interface AlumnoControllerSpec {

    @Operation(
        summary = "Crear un nuevo alumno",
        description = "Registra un nuevo alumno en el sistema. El ID debe ser único y todos los campos son obligatorios. " +
                     "Implementado usando arquitectura hexagonal con casos de uso y puertos.",
        operationId = "crearAlumno"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Alumno creado exitosamente",
            content = @Content(schema = @Schema(implementation = Void.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Error de validación en los datos del alumno",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON_VALUE,
                schema = @Schema(implementation = ErrorResponse.class)
            )
        ),
        @ApiResponse(
            responseCode = "409",
            description = "Ya existe un alumno con el ID especificado",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON_VALUE,
                schema = @Schema(implementation = ErrorResponse.class)
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON_VALUE,
                schema = @Schema(implementation = ErrorResponse.class)
            )
        )
    })
    Mono<Void> crearAlumno(
        @Parameter(
            description = "Datos del alumno a crear",
            required = true,
            schema = @Schema(implementation = AlumnoRestRequestDto.class)
        )
        @Valid @RequestBody AlumnoRestRequestDto alumnoRequest
    );

    @Operation(
        summary = "Obtener alumnos activos",
        description = "Retorna una lista de todos los alumnos que tienen estado ACTIVO en el sistema. " +
                     "Implementado usando arquitectura hexagonal con casos de uso y puertos.",
        operationId = "obtenerAlumnosActivos"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de alumnos activos obtenida exitosamente",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON_VALUE,
                schema = @Schema(implementation = AlumnoRestResponseDto.class)
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON_VALUE,
                schema = @Schema(implementation = ErrorResponse.class)
            )
        )
    })
    Flux<AlumnoRestResponseDto> obtenerAlumnosActivos();
}