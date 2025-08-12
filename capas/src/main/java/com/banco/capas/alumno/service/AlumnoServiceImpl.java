package com.banco.capas.alumno.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.banco.capas.alumno.dto.AlumnoRequestDto;
import com.banco.capas.alumno.dto.AlumnoResponseDto;
import com.banco.capas.alumno.exception.AlumnoYaExisteException;
import com.banco.capas.alumno.mapper.AlumnoMapper;
import com.banco.capas.alumno.model.AlumnoEntity;
import com.banco.capas.alumno.model.EstadoAlumno;
import com.banco.capas.alumno.repository.AlumnoRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class AlumnoServiceImpl implements AlumnoService {
    
    private final AlumnoRepository alumnoRepository;
    private final AlumnoMapper alumnoMapper;
    
    @Override
    public Mono<Void> crearAlumno(AlumnoRequestDto alumnoRequest) {
        log.info("Creando alumno con ID: {}", alumnoRequest.id());
        
        return alumnoRepository.existsById(alumnoRequest.id())
                .flatMap(exists -> {
                    if (exists) {
                        log.warn("Intento de crear alumno con ID duplicado: {}", alumnoRequest.id());
                        return Mono.error(new AlumnoYaExisteException(alumnoRequest.id()));
                    }
                    
                    AlumnoEntity alumno = alumnoMapper.toEntity(alumnoRequest);
                    
                    return alumnoRepository.save(alumno)
                            .doOnSuccess(savedAlumno -> log.info("Alumno creado exitosamente: {}", savedAlumno.getId()))
                            .then();
                });
    }
    
    @Override
    public Flux<AlumnoResponseDto> obtenerAlumnosActivos() {
        log.info("Obteniendo todos los alumnos activos");
        
        return alumnoRepository.findByEstado(EstadoAlumno.ACTIVO)
                .map(alumnoMapper::toResponseDto)
                .doOnComplete(() -> log.info("Consulta de alumnos activos completada"));
    }
}
