package com.banco.hexagonal.alumno.adapter.outbound.mapper;

import com.banco.hexagonal.alumno.application.dto.AppAlumnoResponseDto;
import com.banco.hexagonal.alumno.adapter.inbound.rest.dto.AlumnoRestResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface AlumnoOutboundMapper {

    AlumnoRestResponseDto toRestResponseDto(AppAlumnoResponseDto appResponseDto);
}
