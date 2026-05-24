package es.etg.daw.dawes.java.rest.restfull.ski;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Alumno;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.AlumnoId;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.repository.AlumnoRepository;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.repository.mock.AlumnoFactory;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.repository.mock.AlumnoRepositoryMockImpl;

public class AlumnoRepositoryMockImplTest {

    AlumnoRepository repository;

    @BeforeEach
    void setUp() {
        repository = new AlumnoRepositoryMockImpl();
    }

    @Test
    void save() {
        var alumno = AlumnoFactory.create();

        Alumno saved = repository.save(alumno);

        assertAll(
            () -> assertNotNull(saved, "El alumno guardado no debe ser nulo"),
            () -> assertNotNull(saved.getId(), "El alumno guardado debe tener un ID asignado"),
            () -> assertTrue(repository.getById(saved.getId()).isPresent(), "El alumno guardado debe poder recuperarse"),
            () -> assertEquals(saved, repository.getById(saved.getId()).get(), "El alumno recuperado debe ser el mismo")
        );
    }

    @Test
    void getAll() {
        var alumnos = repository.getAll();

        assertAll(
            () -> assertNotNull(alumnos, "La lista de alumnos no debe ser nula"),
            () -> assertEquals(AlumnoFactory.getDemoData().size(), alumnos.size(), "El número de alumnos debe coincidir con los datos demo")
        );
    }

    @Test
    void getById() {
        var alumnos = repository.getAll();
        var idExistente = alumnos.get(0).getId();

        Optional<Alumno> encontrado = repository.getById(idExistente);

        assertAll(
            () -> assertTrue(encontrado.isPresent(), "El alumno con ese ID debe existir"),
            () -> assertEquals(idExistente, encontrado.get().getId(), "El ID del alumno recuperado debe coincidir")
        );
    }

    @Test
    void getById_Inexistente() {
        AlumnoId idInexistente = new AlumnoId(9999);

        Optional<Alumno> encontrado = repository.getById(idInexistente);

        assertTrue(encontrado.isEmpty(), "El alumno no debe existir en el repositorio");
    }

    @Test
    void deleteById() {
        var alumno = AlumnoFactory.create();
        Alumno saved = repository.save(alumno);
        AlumnoId id = saved.getId();

        repository.deteteById(id);

        assertTrue(repository.getById(id).isEmpty(), "El alumno debe eliminarse correctamente del repositorio");
    }
}
