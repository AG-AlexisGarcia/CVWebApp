package edu.altair.AppWebCV.services;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.altair.AppWebCV.dtos.CurriculumDto;
import edu.altair.AppWebCV.dtos.PerfilDto;
import edu.altair.AppWebCV.entities.Alumno;
import edu.altair.AppWebCV.entities.Aptitud;
import edu.altair.AppWebCV.entities.Experiencia;
import edu.altair.AppWebCV.entities.Formacion;
import edu.altair.AppWebCV.repositories.AlumnoRepository;
import edu.altair.AppWebCV.repositories.AptitudRepository;
import edu.altair.AppWebCV.repositories.ExperienciaRepository;
import edu.altair.AppWebCV.repositories.FormacionRepository;

@Service
public class CurriculumService {

    private final AlumnoRepository alumnoRepository;
    private final ExperienciaRepository experienciaRepository;
    private final FormacionRepository formacionRepository;
    private final AptitudRepository aptitudRepository;

    public CurriculumService(AlumnoRepository alumnoRepository, ExperienciaRepository experienciaRepository, FormacionRepository formacionRepository, AptitudRepository aptitudRepository) {
        this.alumnoRepository = alumnoRepository;
        this.experienciaRepository = experienciaRepository;
        this.formacionRepository = formacionRepository;
        this.aptitudRepository = aptitudRepository;
    }


    public CurriculumDto obtenerCurriculum(Long alumnoId) {
        
        Alumno alumno = alumnoRepository.findById(alumnoId).orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
        List<Experiencia> experiencias = experienciaRepository.findByAlumnoId(alumnoId);
        List<Formacion> formaciones = formacionRepository.findByAlumnoId(alumnoId);
        List<Aptitud> aptitudes = aptitudRepository.findByAlumnoId(alumnoId);

        PerfilDto perfilDto = new PerfilDto(

        alumno.getNombre(), 
        alumno.getApellidos(), 
        alumno.getFechaNacimiento(), 
        alumno.getLocalidad(), 
        alumno.getDni(), 
        alumno.getEmail(), 
        alumno.getTelefono(), 
        alumno.getSobreMi(), 
        alumno.getPortfolio()
    );

        return new CurriculumDto(perfilDto, experiencias, formaciones, aptitudes);
    }
}
