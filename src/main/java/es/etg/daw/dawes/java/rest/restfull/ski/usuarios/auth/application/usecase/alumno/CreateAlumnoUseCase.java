package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.alumno;


import java.time.LocalDateTime;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.alumno.CreateAlumnoCommand;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Alumno;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.repository.AlumnoRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CreateAlumnoUseCase {
    
    private AlumnoRepository alumnoRepository;

    public Alumno create( CreateAlumnoCommand comando){

        Alumno alumno = Alumno.builder() // Se puede usar comando.id y no getId por usar @Accessors(fluent = true) la clase CreateProductoCommand 
                                    .nombre(comando.nombre())
                                    .edad(comando.edad())
                                    .createdAt(LocalDateTime.now()).build();
        alumnoRepository.save(alumno);
        return alumno;

    }
}