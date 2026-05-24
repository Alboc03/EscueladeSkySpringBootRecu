package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.service.alumno.CreateAlumnoService;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.service.alumno.DeleteAlumnoService;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.service.alumno.EditAlumnoService;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.service.alumno.FindAlumnoService;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.alumno.CreateAlumnoUseCase;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.alumno.DeleteAlumnoUseCase;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.alumno.EditAlumnoUseCase;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.application.usecase.alumno.FindAlumnoUseCase;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.repository.AlumnoRepository;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.jpa.repository.AlumnoEntityJpaRepository;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.jpa.repository.AlumnoJpaRepositoryImpl;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class AlumnoConfig {

    private final AlumnoEntityJpaRepository alumnoRepository;

    // Creo por configuración la instalación que me interesa del alumnoRepository (desde jpa)
    @Bean
    public AlumnoRepository alumnoRepository(){
        return new AlumnoJpaRepositoryImpl(alumnoRepository);
    }

    @Bean
    public CreateAlumnoUseCase createAlumnoUseCase() {
        return new CreateAlumnoUseCase(alumnoRepository());
    }

    @Bean
    public CreateAlumnoService createAlumnoService() {
        return new CreateAlumnoService(createAlumnoUseCase());
    }

    @Bean
    public FindAlumnoUseCase findAlumnoUseCase() {
        return new FindAlumnoUseCase(alumnoRepository());
    }

    @Bean
    public FindAlumnoService findAlumnoService() {
        return new FindAlumnoService(findAlumnoUseCase());
    }

    @Bean
    public DeleteAlumnoUseCase deleteAlumnoUseCase() {
        return new DeleteAlumnoUseCase(alumnoRepository());
    }

    @Bean
    public DeleteAlumnoService deleteAlumnoService() {
        return new DeleteAlumnoService(deleteAlumnoUseCase());
    }

    @Bean
    public EditAlumnoUseCase editAlumnoUseCase() {
        return new EditAlumnoUseCase(alumnoRepository());
    }

    @Bean
    public EditAlumnoService editAlumnoService() {
        return new EditAlumnoService(editAlumnoUseCase());
    }
}