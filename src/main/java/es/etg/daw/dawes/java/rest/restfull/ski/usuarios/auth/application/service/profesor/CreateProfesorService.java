package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.service.profesor;

import org.springframework.stereotype.Service;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.profesor.CreateProfesorCommand;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.profesor.CreateProfesorUseCase;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Profesor;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class CreateProfesorService {

    private final CreateProfesorUseCase createProfesorUseCase;

    public Profesor createProfesor(CreateProfesorCommand comando) {

        Profesor profesor = createProfesorUseCase.create(comando);

        return profesor;
    }
}