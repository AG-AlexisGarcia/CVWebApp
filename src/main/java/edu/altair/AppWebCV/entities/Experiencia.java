package edu.altair.AppWebCV.entities;

import java.time.LocalDate;

import jakarta.persistence.*;


/**
 * Entidad que representa una experiencia laboral en el sistema.
 * Experiencia
 */
@Entity
@Table(name = "experiencias")
public class Experiencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "puesto" , nullable = false)
    private String puesto;

    @Column(name = "empresa" , nullable = false)
    private String empresa;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin", nullable = true)
    private LocalDate fechaFin;

    @Column(name = "descripcion", length = 500 )
    private String descripcion;

    @ManyToOne ( fetch = FetchType.LAZY )
    @JoinColumn(name = "alumno_id", nullable = false)
    private Alumno alumno;

    public Experiencia() {
    }

    public Experiencia(String puesto, String empresa, LocalDate fechaInicio, LocalDate fechaFin, String descripcion, Alumno alumno) {
        this.puesto = puesto;
        this.empresa = empresa;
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

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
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

