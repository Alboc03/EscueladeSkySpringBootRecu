package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder

public class Alumno {
    private AlumnoId id;
	private String nombre;
	private int edad;
	private LocalDateTime createdAt;

	//Agregamos el profesor
    private ProfesorId profesor;
}

