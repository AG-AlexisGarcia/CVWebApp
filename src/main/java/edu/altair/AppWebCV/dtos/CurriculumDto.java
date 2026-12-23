package edu.altair.AppWebCV.dtos;

import java.util.List;

import edu.altair.AppWebCV.entities.*;

public record CurriculumDto(
    
    PerfilDto perfil,
    List<Experiencia> experiencias,
    List<Formacion> formaciones,
    List<Aptitud> aptitudes


){}
