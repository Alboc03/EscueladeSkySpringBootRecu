package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.profesor;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.profesor.EditProfesorCommand;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.error.ProfesorNotFoundException;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Profesor;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.repository.ProfesorRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EditProfesorUseCase {

    private final ProfesorRepository profesorRepository;
    
    public Profesor update(EditProfesorCommand command) {
        return profesorRepository.getById(command.id())
                .map(p -> { // Actualizamos los atributos del objeto
                    p.setNombre(command.nombre());
                    return profesorRepository.save(p);
                })
                .orElseThrow(() -> new ProfesorNotFoundException(command.id().getValue()));
    }
}
