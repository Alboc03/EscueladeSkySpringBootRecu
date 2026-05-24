package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.command.alumno;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Accessors;

//Esta clase tiene los datos necesarios para crear un Producto
@Getter
@AllArgsConstructor
@Builder
@Accessors(fluent = true) // Así los getters no llevan prefijo get
public class CreateAlumnoCommand {
	
	private String nombre;
	private final int edad;
}
