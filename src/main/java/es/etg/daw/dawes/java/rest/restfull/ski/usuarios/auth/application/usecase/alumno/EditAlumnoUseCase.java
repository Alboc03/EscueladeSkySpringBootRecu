package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.alumno;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.alumno.EditAlumnoCommand;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.error.AlumnoNotFoundException;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Alumno;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.repository.AlumnoRepository;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class EditAlumnoUseCase {

    private final AlumnoRepository alumnoRepository;
    
    public Alumno update(EditAlumnoCommand command) {
        return alumnoRepository.getById(command.id())
                .map(a -> { // Actualizamos los atributos del objeto
                    a.setNombre(command.nombre());
                    a.setEdad(command.edad());
                    return alumnoRepository.save(a);
                })
                .orElseThrow(() -> new AlumnoNotFoundException(command.id().getValue())); // Lo cambiamos
    }

}