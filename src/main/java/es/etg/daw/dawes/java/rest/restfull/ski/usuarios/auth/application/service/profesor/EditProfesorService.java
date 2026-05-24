package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.service.profesor;

import org.springframework.stereotype.Service;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.profesor.EditProfesorCommand;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.profesor.EditProfesorUseCase;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Profesor;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class EditProfesorService {

    private final EditProfesorUseCase editProfesorUseCase;

    public Profesor update(EditProfesorCommand command) {
        return editProfesorUseCase.update(command);
    }

}
