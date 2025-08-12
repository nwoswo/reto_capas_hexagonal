package com.banco.capas.alumno.exception;

public class AlumnoYaExisteException extends RuntimeException {
    
    public AlumnoYaExisteException(Long id) {
        super("Ya existe un alumno con el ID: " + id);
    }
    
    public AlumnoYaExisteException(String message) {
        super(message);
    }
    
    public AlumnoYaExisteException(String message, Throwable cause) {
        super(message, cause);
    }
}
