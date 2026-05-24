package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.service.alumno;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.alumno.DeleteAlumnoUseCase;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.AlumnoId;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class DeleteAlumnoService{

    private final DeleteAlumnoUseCase deleteAlumnoUseCase;

    @CacheEvict
    @CachePut
    public void delete(AlumnoId id) {
        deleteAlumnoUseCase.delete(id);
    }
}

