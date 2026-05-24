package es.etg.daw.dawes.java.rest.restfull.ski;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.jpa.repository.AlumnoEntityJpaRepository;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.repository.mock.AlumnoFactory;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.mapper.AlumnoMapper;

@DataJpaTest(showSql = true)
public class AlumnoEntityJpaRepositoryTest {
    
    @Autowired
    private AlumnoEntityJpaRepository repository;

    @Test
    @Order(1)
    void findAll() {
        var alumnos = repository.findAll();

        assertAll(
                () -> assertNotNull(alumnos),
                () -> assertTrue(!alumnos.isEmpty())
        );
    }

    @Test
    @Order(2)
    void findById(){
        // Crear y guardar un alumno para tener un ID controlado
        var nuevoAlumno = AlumnoMapper.toEntity(AlumnoFactory.create());
        nuevoAlumno.setId(null);
        var alumnoGuardado = repository.save(nuevoAlumno);

        var alumno = repository.findById(alumnoGuardado.getId()).get();

        assertAll(
            () -> assertNotNull(alumno),
            () -> assertEquals(alumno.getId(), alumnoGuardado.getId()),
            () -> assertEquals(alumno.getNombre(), alumnoGuardado.getNombre()),
            () -> assertEquals(alumno.getEdad(), alumnoGuardado.getEdad())
        );
    }

    @Test
    @Order(3)
    void findByName(){
        // Crear y guardar un alumno para tener un nombre controlado
        var nuevoAlumno = AlumnoMapper.toEntity(AlumnoFactory.create());
        nuevoAlumno.setId(null);
        var alumnoGuardado = repository.save(nuevoAlumno);

        var alumno = repository.findByNombre(alumnoGuardado.getNombre());

        assertAll(
            () -> assertNotNull(alumno),
            () -> assertEquals(alumno.getId(), alumnoGuardado.getId()),
            () -> assertEquals(alumno.getNombre(), alumnoGuardado.getNombre()),
            () -> assertEquals(alumno.getEdad(), alumnoGuardado.getEdad())
        );
    }    

    @Test
    @Order(5)
    void create(){
        var nuevo = AlumnoMapper.toEntity(AlumnoFactory.create());
        nuevo.setId(null);
        var alumno = repository.save(nuevo);

        assertAll(
                () -> assertNotNull(alumno),
                () -> assertTrue(alumno.getId() != null)
        );
    }

    @Test
    @Order(10)
    void update(){
        var nuevo = AlumnoMapper.toEntity(AlumnoFactory.create());
        nuevo.setId(null);
        var alumnoGuardado = repository.save(nuevo);
        
        // Modificar el alumno guardado
        alumnoGuardado.setNombre("Nombre Actualizado");
        alumnoGuardado.setEdad(25);
        var alumnoActualizado = repository.save(alumnoGuardado);

        assertAll(
                () -> assertNotNull(alumnoActualizado),
                () -> assertEquals("Nombre Actualizado", alumnoActualizado.getNombre()),
                () -> assertEquals(25, alumnoActualizado.getEdad()),
                () -> assertEquals(alumnoGuardado.getId(), alumnoActualizado.getId())
        );
    }

    @Test
    @Order(15)
    void delete(){
        // Primero crear un alumno para eliminar
        var nuevoAlumno = AlumnoMapper.toEntity(AlumnoFactory.create());
        nuevoAlumno.setId(null);
        var alumnoGuardado = repository.save(nuevoAlumno);
        
        var idEliminar = alumnoGuardado.getId();
        repository.delete(alumnoGuardado);

        var alumnoEliminado = repository.findById(idEliminar).isEmpty();
        assertAll(
                () -> assertTrue(alumnoEliminado)
        );
    }
}