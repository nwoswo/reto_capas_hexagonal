package com.banco.capas.alumno.exception;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.server.ServerWebExchange;

import com.banco.capas.alumno.mapper.AlumnoValidationMapper;

import reactor.core.publisher.Mono;


@Slf4j
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

	private final AlumnoValidationMapper validationMapper;

	/**
	 * Maneja excepciones cuando un alumno ya existe
	 */
	@ExceptionHandler(AlumnoYaExisteException.class)
	public Mono<ResponseEntity<ErrorResponse>> handleAlumnoYaExiste(
			AlumnoYaExisteException ex,
			ServerWebExchange exchange) {

		log.error("Error: Alumno ya existe - {}", ex.getMessage());

		ErrorResponse errorResponse = ErrorResponse.of(
				"ALUMNO_YA_EXISTE",
				ex.getMessage(),
				exchange.getRequest().getPath().value());

		return Mono.just(ResponseEntity
				.status(HttpStatus.CONFLICT)
				.body(errorResponse));
	}

	/**
	 * Maneja errores de validación usando el validation mapper
	 */
	@ExceptionHandler(WebExchangeBindException.class)
	public Mono<ResponseEntity<ErrorResponse>> handleValidationErrors(
			WebExchangeBindException ex,
			ServerWebExchange exchange) {

		log.error("Error de validación: {}", ex.getMessage());

		// Usar el mapper para convertir la excepción a ErrorResponse
		ErrorResponse errorResponse = validationMapper.fromWebExchangeBindException(
				ex,
				exchange.getRequest().getPath().value());

		return Mono.just(ResponseEntity
				.status(HttpStatus.BAD_REQUEST)
				.body(errorResponse));
	}

	/**
	 * Maneja excepciones generales no controladas
	 */
	@ExceptionHandler(Exception.class)
	public Mono<ResponseEntity<ErrorResponse>> handleGenericException(
			Exception ex,
			ServerWebExchange exchange) {

		log.error("Error interno del servidor", ex);

		ErrorResponse errorResponse = ErrorResponse.of(
				"INTERNAL_SERVER_ERROR",
				"Error interno del servidor",
				exchange.getRequest().getPath().value());

		return Mono.just(ResponseEntity
				.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(errorResponse));
	}
}
