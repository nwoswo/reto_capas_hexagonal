package com.banco.hexagonal.alumno.domain.exception;

public class AlumnoYaExisteException extends RuntimeException {
    
    private final Long alumnoId;
    
    public AlumnoYaExisteException(Long id) {
        super("Ya existe un alumno con el ID: " + id);
        this.alumnoId = id;
    }
    
    public AlumnoYaExisteException(String message) {
        super(message);
        this.alumnoId = null;
    }
    
    public AlumnoYaExisteException(String message, Throwable cause) {
        super(message, cause);
        this.alumnoId = null;
    }
    
    public Long getAlumnoId() {
        return alumnoId;
    }
}