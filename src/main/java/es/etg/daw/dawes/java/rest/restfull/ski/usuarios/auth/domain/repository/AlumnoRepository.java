package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.repository;

import java.util.Optional;

import es.etg.daw.dawes.java.rest.restfull.ski.common.domain.repository.CRUDRepository;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Alumno;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.AlumnoId;

public interface AlumnoRepository extends CRUDRepository<Alumno, AlumnoId> {
    
    Optional<Alumno> getByNombre(String nombre);
    
}