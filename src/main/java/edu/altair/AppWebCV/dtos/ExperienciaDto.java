package edu.altair.AppWebCV.dtos;

import java.time.LocalDate;

public record ExperienciaDto(

    String puesto,
    String empresa,
    LocalDate fechaInicio,
    LocalDate fechaFin,
    String descripcion

) {}
