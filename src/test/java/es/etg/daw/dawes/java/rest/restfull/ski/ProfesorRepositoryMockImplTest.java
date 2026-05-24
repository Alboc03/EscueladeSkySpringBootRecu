package es.etg.daw.dawes.java.rest.restfull.ski;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Profesor;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.ProfesorId;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.repository.ProfesorRepository;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.repository.mock.ProfesorFactory;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.repository.mock.ProfesorRepositoryMockImpl;

public class ProfesorRepositoryMockImplTest {

    ProfesorRepository repository;

    @BeforeEach
    void setUp() {
        repository = new ProfesorRepositoryMockImpl();
    }

    @Test
    void save() {
        var profesor = ProfesorFactory.create();

        Profesor saved = repository.save(profesor);

        assertAll(
            () -> assertNotNull(saved, "El profesor guardado no debe ser nulo"),
            () -> assertNotNull(saved.getId(), "El profesor guardado debe tener un ID asignado"),
            () -> assertTrue(repository.getById(saved.getId()).isPresent(), "El profesor guardado debe poder recuperarse"),
            () -> assertEquals(saved, repository.getById(saved.getId()).get(), "El profesor recuperado debe ser el mismo")
        );
    }

    @Test
    void getAll() {
        var profesores = repository.getAll();

        assertAll(
            () -> assertNotNull(profesores, "La lista de profesores no debe ser nula"),
            () -> assertEquals(ProfesorFactory.getDemoData().size(), profesores.size(), "El número de profesores debe coincidir con los datos demo")
        );
    }

    @Test
    void getById() {
        var profesores = repository.getAll();
        var idExistente = profesores.get(0).getId();

        Optional<Profesor> encontrado = repository.getById(idExistente);

        assertAll(
            () -> assertTrue(encontrado.isPresent(), "El profesor con ese ID debe existir"),
            () -> assertEquals(idExistente, encontrado.get().getId(), "El ID del profesor recuperado debe coincidir")
        );
    }

    @Test
    void getById_Inexistente() {
        ProfesorId idInexistente = new ProfesorId(9999);

        Optional<Profesor> encontrado = repository.getById(idInexistente);

        assertTrue(encontrado.isEmpty(), "El profesor no debe existir en el repositorio");
    }

    @Test
    void deleteById() {
        var profesor = ProfesorFactory.create();
        Profesor saved = repository.save(profesor);
        ProfesorId id = saved.getId();

        repository.deteteById(id);

        assertTrue(repository.getById(id).isEmpty(), "El profesor debe eliminarse correctamente del repositorio");
    }
}
