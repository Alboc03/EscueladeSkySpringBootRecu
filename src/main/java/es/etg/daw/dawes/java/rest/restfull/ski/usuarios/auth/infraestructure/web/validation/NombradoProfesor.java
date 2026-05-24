package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.web.validation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = NombradoProfesorValidator.class)
@Documented
public @interface NombradoProfesor {

    // Definimos el mensaje por defecto
    String message() default "{es.etg.daw.dawes.java.rest.restfull.profesores.infraestructure.web.validation.NombradoProfesor}";

    // Permite agrupar validaciones
    Class<?>[] groups() default {};
    
    // Permite definir metadatos o códigos de error específicos
    Class<? extends Payload>[] payload() default {};
}