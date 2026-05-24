package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.mapper;

import java.util.ArrayList;
import java.util.List;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.profesor.CreateProfesorCommand;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.profesor.EditProfesorCommand;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Profesor;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.ProfesorId;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.jpa.entity.ProfesorEntity;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.web.dto.ProfesorRequest;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.web.dto.ProfesorResponse;

public class ProfesorMapper {

    public static CreateProfesorCommand toCommand(ProfesorRequest profesorRequest) {
        return new CreateProfesorCommand(profesorRequest.nombre());
    }

    public static EditProfesorCommand toCommand(int id, ProfesorRequest profesorRequest) {
        // pasamos del int a ProfesorId
        return new EditProfesorCommand(new ProfesorId(id), profesorRequest.nombre());
    }

    public static ProfesorResponse toResponse(Profesor profesor) {
        return new ProfesorResponse(
                profesor.getId().getValue(), // lo pasamos a int
                profesor.getNombre(),
                profesor.getCreatedAt()
        );
    }
    // Convertir de dominio a entidad JPA
    public static ProfesorEntity toEntity(Profesor profesor) {
        ProfesorId id = profesor.getId();
        ProfesorEntity.ProfesorEntityBuilder builder = ProfesorEntity.builder()
                .nombre(profesor.getNombre());

        // Solo asignar ID si ya existe (actualización)
        if (id != null && id.getValue() != null) {
            builder.id(id.getValue());
        }

        return builder.build();
    }

    // Convertir de entidad JPA a dominio
    public static Profesor toDomain(ProfesorEntity entity) {
        return Profesor.builder()
                .id(new ProfesorId(entity.getId()))
                .nombre(entity.getNombre())
                .createdAt(null) // si quieres mapear createdAt desde la entidad, cambia aquí
                .build();
    }

    // Convertir lista de entidades a lista de dominio
    public static List<Profesor> toDomain(List<ProfesorEntity> lista) {
        List<Profesor> profesores = new ArrayList<>();
        for (ProfesorEntity ce : lista) {
            profesores.add(toDomain(ce));
        }
        return profesores;
    }
    
}
