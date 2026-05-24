package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.profesor;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

//Esta clase tiene los datos necesarios para crear un Profesor
@Getter
@AllArgsConstructor
@Accessors(fluent = true) // Así los getters no llevan prefijo get
public class CreateProfesorCommand {
    
    private String nombre;
    
}