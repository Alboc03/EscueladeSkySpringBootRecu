package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.alumno;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.AlumnoId;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

//Esta clase tiene los datos necesarios para editar un Alumno
@Getter
@AllArgsConstructor
@Accessors(fluent = true) // Así los getters no llevan prefijo get
public class EditAlumnoCommand {

    private final AlumnoId id; // Lo cambiamos
    private final String nombre;
    private final int edad;    
}
