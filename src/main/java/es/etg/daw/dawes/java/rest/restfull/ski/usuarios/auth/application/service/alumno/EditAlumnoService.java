package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.service.alumno;

import org.springframework.stereotype.Service;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.alumno.EditAlumnoCommand;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.alumno.EditAlumnoUseCase;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Alumno;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class EditAlumnoService {

    private final EditAlumnoUseCase editAlumnoUseCase;

    // si quieres mantener un alias llamado update, haz que también delegue
    public Alumno update(EditAlumnoCommand comando) {
        return editAlumnoUseCase.update(comando);
    }
}