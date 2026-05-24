package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.web.dto;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Alumno;

public record AlumnoRequest(String nombre, int edad) {
    public AlumnoRequest(Alumno t) {
        this(t.getNombre(), t.getEdad());
    }
}
