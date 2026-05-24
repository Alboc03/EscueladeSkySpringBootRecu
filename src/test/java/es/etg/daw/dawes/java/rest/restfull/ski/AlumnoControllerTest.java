package es.etg.daw.dawes.java.rest.restfull.ski;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.AutoConfigureJsonTesters;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Alumno;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.AlumnoId;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.repository.mock.AlumnoFactory;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.web.dto.AlumnoRequest;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.web.dto.AlumnoResponse;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureJsonTesters
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class AlumnoControllerTest {

    public static String ENDPOINT = "/alumnos";

    private ObjectMapper mapper = new ObjectMapper();

    @Autowired
    MockMvc mockMvc;

    @Autowired
    private JacksonTester<AlumnoRequest> jsonAlumnoRequest;

    @BeforeEach
    public void setUp() {
        mapper.registerModule(new JavaTimeModule());
    }

    @Test
    @Order(1)
    public void getAll() throws Exception {
        int numAlumnos = AlumnoFactory.getDemoData().values().size();

        MockHttpServletResponse response = mockMvc.perform(
            get(ENDPOINT).accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        List<AlumnoResponse> res = mapper.readValue(response.getContentAsString(),
                mapper.getTypeFactory().constructCollectionType(List.class, AlumnoResponse.class));

        assertAll(
            () -> assertEquals(response.getStatus(), HttpStatus.OK.value()),
            () -> assertTrue(res.size() == numAlumnos)
        );
    }

    @Test
    @Order(10)
    public void save() throws Exception {
        Alumno nuevo = AlumnoFactory.create();
        AlumnoRequest req = new AlumnoRequest(nuevo);

        MockHttpServletResponse response = mockMvc.perform(
            post(ENDPOINT)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonAlumnoRequest.write(req).getJson())
                    .accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        AlumnoResponse res = mapper.readValue(response.getContentAsString(), AlumnoResponse.class);

        assertAll(
            () -> assertEquals(response.getStatus(), HttpStatus.CREATED.value()),
            () -> assertEquals(res.nombre(), nuevo.getNombre()),
            () -> assertEquals(res.edad(), nuevo.getEdad()),
            () -> assertEquals(res.profesor(), nuevo.getProfesor().getValue()),
            () -> assertTrue(res.id() > 0)
        );
    }

    @Test
    @Order(11)
    public void saveEmptyNombreShouldFail() throws Exception {
        Alumno nuevo = AlumnoFactory.create();
        nuevo.setNombre(null);
        AlumnoRequest req = new AlumnoRequest(nuevo);

        MockHttpServletResponse response = mockMvc.perform(
            post(ENDPOINT)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonAlumnoRequest.write(req).getJson())
                    .accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        assertAll(
            () -> assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus())
        );
    }

    @Test
    @Order(20)
    public void update() throws Exception {
        Alumno nuevo = AlumnoFactory.create();
        nuevo.setId(new AlumnoId(1));
        AlumnoRequest req = new AlumnoRequest(nuevo);

        MockHttpServletResponse response = mockMvc.perform(
            put(ENDPOINT + "/" + nuevo.getId().getValue())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonAlumnoRequest.write(req).getJson())
                    .accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        AlumnoResponse res = mapper.readValue(response.getContentAsString(), AlumnoResponse.class);

        assertAll(
            () -> assertEquals(response.getStatus(), HttpStatus.OK.value()),
            () -> assertEquals(res.nombre(), nuevo.getNombre()),
            () -> assertEquals(res.edad(), nuevo.getEdad()),
            () -> assertEquals(res.profesor(), nuevo.getProfesor().getValue()),
            () -> assertEquals(res.id(), nuevo.getId().getValue())
        );
    }

    @Test
    @Order(30)
    public void deletee() throws Exception {
        Alumno nuevo = AlumnoFactory.create();
        nuevo.setId(new AlumnoId(1));
        AlumnoRequest req = new AlumnoRequest(nuevo);

        MockHttpServletResponse response = mockMvc.perform(
            delete(ENDPOINT + "/" + nuevo.getId().getValue())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonAlumnoRequest.write(req).getJson())
                    .accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        assertAll(
            () -> assertEquals(response.getStatus(), HttpStatus.NO_CONTENT.value())
        );
    }
}


