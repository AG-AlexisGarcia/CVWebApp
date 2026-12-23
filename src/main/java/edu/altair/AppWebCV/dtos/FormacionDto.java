package edu.altair.AppWebCV.dtos;

import java.time.LocalDate;

public record FormacionDto(

    String titulo,
    String institucion,
    LocalDate fechaInicio,
    LocalDate fechaFin,
    String descripcion

) {}