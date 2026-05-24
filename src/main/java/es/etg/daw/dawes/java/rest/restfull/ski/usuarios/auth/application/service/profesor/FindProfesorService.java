package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.service.profesor;
import java.util.List;

import org.springframework.stereotype.Service;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.profesor.FindProfesorUseCase;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Profesor;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class FindProfesorService {

    private final FindProfesorUseCase findProfesorUseCase;

    public List<Profesor> findAll() {
        return findProfesorUseCase.findAll();
    }

}