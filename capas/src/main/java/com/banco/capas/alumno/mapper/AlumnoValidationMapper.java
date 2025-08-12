package com.banco.capas.alumno.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.support.WebExchangeBindException;

import com.banco.capas.alumno.exception.ErrorResponse;

import java.util.List;
import java.util.stream.Collectors;


@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface AlumnoValidationMapper {

    default List<String> extractFieldErrors(BindingResult bindingResult) {
        return bindingResult.getFieldErrors()
                .stream()
                .map(this::formatFieldError)
                .collect(Collectors.toList());
    }

    default List<String> extractGlobalErrors(BindingResult bindingResult) {
        return bindingResult.getGlobalErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.toList());
    }


    default ErrorResponse fromWebExchangeBindException(WebExchangeBindException exception, String path) {
        List<String> fieldErrors = extractFieldErrors(exception.getBindingResult());
        List<String> globalErrors = extractGlobalErrors(exception.getBindingResult());
        
        // Combinar errores de campo y globales
        java.util.List<String> allErrors = new java.util.ArrayList<>(fieldErrors);
        allErrors.addAll(globalErrors);
        
        return ErrorResponse.of(
                "VALIDATION_ERROR",
                "Error de validación en los datos enviados",
                path,
                allErrors
        );
    }

    default String formatFieldError(FieldError fieldError) {
        return String.format("%s: %s", fieldError.getField(), fieldError.getDefaultMessage());
    }

  
}
