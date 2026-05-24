package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.jpa.repository;

import java.util.List;
import java.util.Optional;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Alumno;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.AlumnoId;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.repository.AlumnoRepository;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.jpa.entity.AlumnoEntity;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.mapper.AlumnoMapper;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AlumnoJpaRepositoryImpl implements AlumnoRepository {

    private final AlumnoEntityJpaRepository repository;

    @Override
    public Alumno save(Alumno t) {

        AlumnoEntity alumno = AlumnoMapper.toEntity(t);
        return AlumnoMapper.toDomain(repository.save(alumno));
    }

    @Override
    public List<Alumno> getAll() {
        return AlumnoMapper.toDomain(repository.findAll());
    }

    @Override
    public Optional<Alumno> getById(AlumnoId id) {

        Optional<AlumnoEntity> ae = repository.findById(id.getValue());

        if (ae.isEmpty()) {
            return Optional.empty();
        } else {
            return Optional.of(AlumnoMapper.toDomain(ae.get()));
        }
    }

    @Override
    public void deteteById(AlumnoId id) {
        repository.deleteById(id.getValue());
    }

    @Override
    public Optional<Alumno> getByNombre(String nombre) {
        AlumnoEntity alumno = repository.findByNombre(nombre);
        if (alumno != null)
            return Optional.of(AlumnoMapper.toDomain(alumno));
        else
            return Optional.empty();
    }
}