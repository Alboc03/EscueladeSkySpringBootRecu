package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.profesor;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.ProfesorId;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.repository.ProfesorRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteProfesorUseCase {

    private final ProfesorRepository profesorRepository;
    
    public void delete(ProfesorId id) {
        profesorRepository.deteteById(id);
    }
}