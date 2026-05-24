package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.repository.mock;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.Profesor;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.model.ProfesorId;
import es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.domain.repository.ProfesorRepository;

@Repository
public class ProfesorRepositoryMockImpl implements ProfesorRepository {

    private final Map<ProfesorId, Profesor> profesores = ProfesorFactory.getDemoData();

    // Mejora para calcular el id de la creación que viene vacío
    @Override
    public Profesor save(Profesor p) {
        // create
        if (p.getId() == null) p.setId(new ProfesorId(obtenerSiguienteId()));

        profesores.put(p.getId(), p);
        return p;
    }

    private int obtenerSiguienteId() {
        ProfesorId ultimo = null;
        if (!profesores.isEmpty()) {
            Collection<Profesor> lista = profesores.values();

            for (Profesor prof : lista) {
                ultimo = prof.getId();
            }
        }
        return ultimo.getValue() + 1;
    }

    @Override
    public Optional<Profesor> getById(ProfesorId id) {
        // Un optional puede tener un valor o no. Si no existe el profesor devuelve Optional.empty
        return Optional.ofNullable(profesores.get(id));
    }

    @Override
    public void deteteById(ProfesorId id) {
        profesores.remove(id);
    }

    @Override
    public List<Profesor> getAll() {
        return new ArrayList<>(profesores.values());
    }

    @Override
    public Optional<Profesor> getByName(String name) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getByName'");
    }

}