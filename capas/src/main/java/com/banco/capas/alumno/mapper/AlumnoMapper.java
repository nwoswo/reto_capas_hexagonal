package com.banco.capas.alumno.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

import com.banco.capas.alumno.dto.AlumnoRequestDto;
import com.banco.capas.alumno.dto.AlumnoResponseDto;
import com.banco.capas.alumno.model.AlumnoEntity;


@Mapper(componentModel = "spring")
public interface AlumnoMapper {

    AlumnoMapper INSTANCE = Mappers.getMapper(AlumnoMapper.class);

    AlumnoEntity toEntity(AlumnoRequestDto alumnoRequestDto);

    AlumnoResponseDto toResponseDto(AlumnoEntity alumno);

    AlumnoResponseDto requestToResponse(AlumnoRequestDto alumnoRequestDto);
}
