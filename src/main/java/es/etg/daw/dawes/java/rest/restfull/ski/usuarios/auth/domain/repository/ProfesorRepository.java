package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.repository;

import java.util.Optional;

import es.etg.daw.dawes.java.rest.restfull.ski.common.domain.repository.CRUDRepository;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Profesor;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.ProfesorId;

public interface ProfesorRepository extends CRUDRepository<Profesor, ProfesorId> {

    Optional<Profesor> getByName(String name);
    
}
