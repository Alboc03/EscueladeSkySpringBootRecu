package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.mapper;

import java.util.ArrayList;
import java.util.List;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.alumno.CreateAlumnoCommand;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.alumno.EditAlumnoCommand;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Alumno;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.AlumnoId;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.ProfesorId;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.jpa.entity.AlumnoEntity;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.jpa.entity.ProfesorEntity;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.web.dto.AlumnoRequest;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.web.dto.AlumnoResponse;

public class AlumnoMapper {

    public static CreateAlumnoCommand toCommand(AlumnoRequest alumnoRequest){
        return new CreateAlumnoCommand(alumnoRequest.nombre(),alumnoRequest.edad());
    }

    public static EditAlumnoCommand toCommand(int id, AlumnoRequest alumnoRequest){
        // pasamos del int a AlumnoId
        return new EditAlumnoCommand(new AlumnoId(id), alumnoRequest.nombre(),alumnoRequest.edad());
    }

    public static AlumnoResponse toResponse(Alumno alumno){
    return new AlumnoResponse(
            alumno.getId().getValue(),       // lo pasamos a int
            alumno.getNombre(),
            alumno.getEdad(),
            alumno.getCreatedAt(),
            alumno.getProfesor().getValue() // agregamos la categoría
    );
    }
    public static AlumnoEntity toEntity(Alumno a){

        // Defino el profesor
        ProfesorEntity prof = new ProfesorEntity();
        prof.setId(a.getProfesor().getValue());

        AlumnoId id = a.getId();

        return AlumnoEntity.builder()
                .id(id != null ? id.getValue() : null)
                .nombre(a.getNombre())
                .edad(a.getEdad())
                .fechaCreacion(a.getCreatedAt())
                .profesor(prof)
                .build();
    }

    public static Alumno toDomain(AlumnoEntity a){

            return Alumno.builder()
                    .id(new AlumnoId(a.getId()))
                    .nombre(a.getNombre())
                    .edad(a.getEdad())
                    .createdAt(a.getFechaCreacion())
                    .profesor(new ProfesorId(a.getProfesor().getId()))
                    .build();
    }

    public static List<Alumno> toDomain(List<AlumnoEntity> lista){

            List<Alumno> la = new ArrayList<>();

            for(AlumnoEntity ae : lista){
                la.add(toDomain(ae));
            }

            return la;
    }
    
}
