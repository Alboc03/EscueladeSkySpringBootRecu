package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.profesor;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.ProfesorId;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

//Esta clase tiene los datos necesarios para editar un Profesor
@Getter
@AllArgsConstructor
@Accessors(fluent = true) // Así los getters no llevan prefijo get
public class EditProfesorCommand {
    
    private final ProfesorId id; 
    private final String nombre;
    
}
