package com.banco.hexagonal.alumno.adapter.inbound.mapper;

import com.banco.hexagonal.alumno.application.command.CrearAlumnoCommand;
import com.banco.hexagonal.alumno.adapter.inbound.rest.dto.AlumnoRestRequestDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface AlumnoInboundMapper {


    CrearAlumnoCommand toCrearAlumnoCommand(AlumnoRestRequestDto restRequestDto);
}
