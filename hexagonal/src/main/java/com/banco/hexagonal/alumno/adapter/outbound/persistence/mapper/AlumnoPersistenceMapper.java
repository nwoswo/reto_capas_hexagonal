package com.banco.hexagonal.alumno.adapter.outbound.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.banco.hexagonal.alumno.adapter.outbound.persistence.entity.AlumnoEntity;
import com.banco.hexagonal.alumno.domain.model.Alumno;


@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface AlumnoPersistenceMapper {

    AlumnoEntity toEntity(Alumno domainAlumno);

    default Alumno toDomain(AlumnoEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return new Alumno(
            entity.getId(),
            entity.getNombre(),
            entity.getApellido(),
            entity.getEstado(),
            entity.getEdad()
        );
    }
}