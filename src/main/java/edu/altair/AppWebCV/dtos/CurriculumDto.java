package edu.altair.AppWebCV.dtos;

import java.util.List;

import edu.altair.AppWebCV.entities.*;

/**
 * Record que representa los datos del currículum de un alumno.
 * CurriculumDto
 * @param perfil
 * @param experiencias
 * @param formaciones
 * @param aptitudes
 */
public record CurriculumDto(
    
    PerfilDto perfil,
    List<Experiencia> experiencias,
    List<Formacion> formaciones,
    List<Aptitud> aptitudes


){}
