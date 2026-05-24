package es.etg.daw.dawes.java.rest.restfull.ski;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.jpa.repository.ProfesorEntityJpaRepository;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.repository.mock.ProfesorFactory;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.mapper.ProfesorMapper;

@DataJpaTest(showSql = true)
public class ProfesorEntityJpaRepositoryTest {
    
    @Autowired
    private ProfesorEntityJpaRepository repository;

    @Test
    @Order(1)
    void findAll() {
        var profesores = repository.findAll();

        assertAll(
                () -> assertNotNull(profesores),
                () -> assertTrue(!profesores.isEmpty())
        );
    }

     @Test
    @Order(2)
    void findById(){
        update(); // Actualizo y recupero el dato controlado
        var p = ProfesorFactory.create(); //Profesor actualizado antes, vamos a ve rsi está bien

        var prof = repository.findById(p.getId().getValue()).get();

        assertAll(
            () -> assertNotNull(prof),
            () -> assertEquals(prof.getId(), p.getId().getValue()),
            () -> assertEquals(prof.getNombre(), p.getNombre())
        );
    }


    

    @Test
    @Order(5)
    void create(){
        var nuevo = ProfesorMapper.toEntity(ProfesorFactory.create());
        nuevo.setId(null);
        var prof = repository.save(nuevo);

        assertAll(
            () -> assertNotNull(prof),
            () -> assertTrue(prof.getId()!=null)
            );
    }

    @Test
    @Order(10)
    void update(){
        var nuevo = ProfesorMapper.toEntity(ProfesorFactory.create());
        var prof = repository.save(nuevo);

                assertAll(
                () -> assertNotNull(prof),
                () -> assertTrue(prof.getId()!=null)
        );
    }


    @Test
    @Order(15)
    void delete(){
        var cat = repository.findById(1); 
        repository.delete(cat.get());

        var catEliminada = repository.findById(1).isEmpty();
        assertAll(
            () -> assertTrue(catEliminada)
        );
    }

}
