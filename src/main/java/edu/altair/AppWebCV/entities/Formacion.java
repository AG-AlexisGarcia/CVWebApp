package edu.altair.AppWebCV.entities;

import java.time.LocalDate;

import jakarta.persistence.*;


/**
 * Entidad que representa una formación en el sistema.
 * Formacion
 */
@Entity
@Table(name = "formaciones")
public class Formacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo" , nullable = false)
    private String titulo;

    @Column(name = "institucion" , nullable = false)
    private String institucion;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin", nullable = true)
    private LocalDate fechaFin;

    @Column(name = "descripcion", length = 500 )
    private String descripcion;

    @ManyToOne ( fetch = FetchType.LAZY )
    @JoinColumn(name = "alumno_id", nullable = false)
    private Alumno alumno;

    public Formacion() {
    }

    public Formacion(String titulo, String institucion, LocalDate fechaInicio, LocalDate fechaFin, String descripcion, Alumno alumno) {
        this.titulo = titulo;
        this.institucion = institucion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.descripcion = descripcion;
        this.alumno = alumno;
    }

// getters y settters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }


}


