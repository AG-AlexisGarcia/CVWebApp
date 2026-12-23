package edu.altair.AppWebCV.services;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.altair.AppWebCV.dtos.ExperienciaDto;
import edu.altair.AppWebCV.entities.Alumno;
import edu.altair.AppWebCV.entities.Experiencia;
import edu.altair.AppWebCV.repositories.AlumnoRepository;
import edu.altair.AppWebCV.repositories.ExperienciaRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ExperienciaService {

    private final ExperienciaRepository experienciaRepository;
    private final AlumnoRepository alumnoRepository;

    public ExperienciaService(ExperienciaRepository experienciaRepository, AlumnoRepository alumnoRepository) {
        this.experienciaRepository = experienciaRepository;
        this.alumnoRepository = alumnoRepository;
    }

   public List<Experiencia> getExperienciasByAlumno(Long alumnoId) {
        return experienciaRepository.findByAlumnoId(alumnoId);
    }

    @Transactional
    public void guardarExperiencia(Long alumnoId, ExperienciaDto dto) {
        Alumno alumno = alumnoRepository.findById(alumnoId).orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
        Experiencia experiencia = new Experiencia(dto.puesto(), dto.empresa(), dto.fechaInicio(), dto.fechaFin(), dto.descripcion(), alumno);
        experiencia.setAlumno(alumno);
        experienciaRepository.save(experiencia);
    }

    @Transactional
    public void eliminarExperiencia(Long id, Long alumnoId) {
        experienciaRepository.deleteByIdAndAlumnoId(id, alumnoId);
    }

}

