package edu.altair.AppWebCV.dtos;

import java.time.LocalDate;

/**
 * Record que representa los datos de una experiencia laboral.
 * ExperienciaDto
 * @param puesto
 * @param empresa
 * @param fechaInicio
 * @param fechaFin
 * @param descripcion
 */
public record ExperienciaDto(

    String puesto,
    String empresa,
    LocalDate fechaInicio,
    LocalDate fechaFin,
    String descripcion

) {}
