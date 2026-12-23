package edu.altair.AppWebCV.entities;


import jakarta.persistence.*;


/**
 * Entidad que representa una aptitud en el sistema.
 * Aptitud
 */
@Entity
@Table(name = "aptitudes")
public class Aptitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;  

    @Column(name = "nivel", nullable = false)
    private String nivel;

    @ManyToOne ( fetch = FetchType.LAZY )
    @JoinColumn(name = "alumno_id", nullable = false)
    private Alumno alumno;

    public Aptitud() {
    }

    public Aptitud(String nombre, String nivel, Alumno alumno) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.alumno = alumno;
    }

// getters y settters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

     public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

}

