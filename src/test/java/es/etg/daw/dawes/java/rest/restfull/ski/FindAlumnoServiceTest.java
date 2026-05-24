package es.etg.daw.dawes.java.rest.restfull.ski;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.service.alumno.FindAlumnoService;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.alumno.FindAlumnoUseCase;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.repository.mock.AlumnoFactory;

@ExtendWith(MockitoExtension.class)
public class FindAlumnoServiceTest {

    @Mock
    private FindAlumnoUseCase findAlumnosUseCase;

    @InjectMocks
    private FindAlumnoService findAlumnosService;

    @Test
    void findAll() {
        when(findAlumnosUseCase.findAll())
                .thenReturn(List.copyOf(AlumnoFactory.getDemoData().values()));

        var list = findAlumnosService.findAll();

        assertAll(
                () -> assertNotNull(list),
                () -> assertEquals(AlumnoFactory.getDemoData().values().size(), list.size())
        );

        verify(findAlumnosUseCase, times(1))
                .findAll();
    }
}