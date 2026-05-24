package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.jpa.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Entity
@Data
@AllArgsConstructor
@Builder
@Table(name = "PROFESORES")
public class ProfesorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

     // Relación One-to-Many: Lado no propietario
    @OneToMany(mappedBy = "profesor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AlumnoEntity> alumnos = new ArrayList<AlumnoEntity>();


    // --- Constructores ---

    public ProfesorEntity() {
    }

    public ProfesorEntity(Integer id, String nombre, LocalDateTime fechaCreacion) {
        this.id = id;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
    }
    //Métodos auxiliares para sincronizar alumnos y profesores
    public void addAlumno(AlumnoEntity alumno) {
        this.alumnos.add(alumno);
        alumno.setProfesor(this); // Sincroniza el lado Alumno
    }

    public void removeAlumno(AlumnoEntity alumno) {
        this.alumnos.remove(alumno);
        alumno.setProfesor(null); // Desvincula el Alumno
    }
}
