package edu.altair.AppWebCV.dtos;

import java.time.LocalDate;


/**
 * Record que representa los datos de una formación.
 * FormacionDto
 * @param titulo
 * @param institucion
 * @param fechaInicio
 * @param fechaFin
 * @param descripcion
 */
public record FormacionDto(

    String titulo,
    String institucion,
    LocalDate fechaInicio,
    LocalDate fechaFin,
    String descripcion

) {}