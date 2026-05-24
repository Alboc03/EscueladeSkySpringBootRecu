package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.profesor;

import java.time.LocalDateTime;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.profesor.CreateProfesorCommand;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Profesor;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.repository.ProfesorRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CreateProfesorUseCase {

    private ProfesorRepository profesorRepository;

    public Profesor create(CreateProfesorCommand comando) {

        Profesor profesor = Profesor.builder()
                .nombre(comando.nombre()) // Gracias a @Accessors(fluent = true)
                .createdAt(LocalDateTime.now())
                .build();

        profesorRepository.save(profesor);
        return profesor;
    }
}
