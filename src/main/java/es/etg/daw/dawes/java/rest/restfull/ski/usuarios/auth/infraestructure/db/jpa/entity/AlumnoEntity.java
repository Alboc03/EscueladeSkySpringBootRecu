package es.etg.daw.dawes.java.rest.restfull.ski.usuarios.auth.infraestructure.db.jpa.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Entity
@Data
@AllArgsConstructor
@Builder
@Table(name = "ALUMNOS")
public class AlumnoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Basic(optional = true)
    @Column(name = "edad")
    private Integer edad;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;    

    // Relación Many-to-One
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profesor_id", nullable = false)
    private ProfesorEntity profesor;

    public AlumnoEntity() {
    }

    public AlumnoEntity(Integer id, String nombre, Integer edad, ProfesorEntity profesor, LocalDateTime fechaCreacion) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.profesor = profesor;
        this.fechaCreacion = fechaCreacion;
    }
}