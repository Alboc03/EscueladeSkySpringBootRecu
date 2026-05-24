package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.service.profesor;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.profesor.DeleteProfesorUseCase;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.ProfesorId;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class DeleteProfesorService {

    private final DeleteProfesorUseCase deleteProfesorUseCase;

    @CacheEvict
    @CachePut
    public void delete(ProfesorId id) {
        deleteProfesorUseCase.delete(id);
    }

}
