package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.alumno;


import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.AlumnoId;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.repository.AlumnoRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteAlumnoUseCase {

    private final AlumnoRepository alumnoRepository;
    
    public void delete(AlumnoId id) {  // Lo cambiamos
        alumnoRepository.deteteById(id);
    }
}