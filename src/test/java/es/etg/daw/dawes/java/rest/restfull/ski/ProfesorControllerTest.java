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

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.ProfesorId;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.repository.mock.ProfesorFactory;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.web.dto.ProfesorRequest;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.web.dto.ProfesorResponse;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureJsonTesters
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class ProfesorControllerTest {

    public static String ENDPOINT = "/profesores";

    private ObjectMapper mapper = new ObjectMapper();

    @Autowired
    MockMvc mockMvc;

    @Autowired
    private JacksonTester<ProfesorRequest> jsonProfesorRequest;


    @BeforeEach
    public void setUp() {
        mapper.registerModule(new JavaTimeModule());
    }

    @Test
    @Order(1)
    public void getAll() throws Exception {
        int numProfesores = ProfesorFactory.getDemoData().values().size();

        MockHttpServletResponse response = mockMvc.perform(
                get(ENDPOINT).accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        List<ProfesorResponse> res = mapper.readValue(response.getContentAsString(),
                mapper.getTypeFactory().constructCollectionType(List.class, ProfesorResponse.class));

        assertAll(
                () -> assertEquals(HttpStatus.OK.value(), response.getStatus()),
                () -> assertTrue(res.size() == numProfesores)
        );
    }

    @Test
    @Order(10)
    public void save() throws Exception {
        String nombreValido = "ProfesorValido";
        ProfesorRequest req = new ProfesorRequest(nombreValido);

        MockHttpServletResponse response = mockMvc.perform(
                post(ENDPOINT)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonProfesorRequest.write(req).getJson())
                        .accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        ProfesorResponse res = mapper.readValue(response.getContentAsString(), ProfesorResponse.class);

        assertAll(
                () -> assertEquals(HttpStatus.CREATED.value(), response.getStatus()),
                () -> assertEquals(res.nombre(), nombreValido),
                () -> assertTrue(res.id() > 0)
        );
    }

    @Test
    @Order(11)
    public void saveEmptyNombreShouldFail() throws Exception {
        ProfesorRequest req = new ProfesorRequest("");

        MockHttpServletResponse response = mockMvc.perform(
                post(ENDPOINT)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonProfesorRequest.write(req).getJson())
                        .accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
    }

    @Test
    @Order(20)
    public void update() throws Exception {
        String nombreEditado = "NombreEditado";
        ProfesorId id = new ProfesorId(1);
        ProfesorRequest req = new ProfesorRequest(nombreEditado);

        MockHttpServletResponse response = mockMvc.perform(
                put(ENDPOINT + "/" + id.getValue())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonProfesorRequest.write(req).getJson())
                        .accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        ProfesorResponse res = mapper.readValue(response.getContentAsString(), ProfesorResponse.class);

        assertAll(
                () -> assertEquals(HttpStatus.OK.value(), response.getStatus()),
                () -> assertEquals(res.nombre(), nombreEditado),
                () -> assertEquals(res.id(), id.getValue())
        );
    }

    @Test
    @Order(30)
    public void deletes() throws Exception {
        ProfesorId id = new ProfesorId(1);

        MockHttpServletResponse response = mockMvc.perform(
                delete(ENDPOINT + "/" + id.getValue())
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        assertAll(
                () -> assertEquals(HttpStatus.NO_CONTENT.value(), response.getStatus())
        );
    }
}