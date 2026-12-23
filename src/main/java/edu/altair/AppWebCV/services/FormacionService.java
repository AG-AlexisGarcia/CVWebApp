package edu.altair.AppWebCV.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.altair.AppWebCV.dtos.FormacionDto;
import edu.altair.AppWebCV.entities.Alumno;
import edu.altair.AppWebCV.entities.Formacion;
import edu.altair.AppWebCV.repositories.AlumnoRepository;
import edu.altair.AppWebCV.repositories.FormacionRepository;

@Service
public class FormacionService {

    private final FormacionRepository formacionRepository;
    private final AlumnoRepository alumnoRepository;

    public FormacionService(FormacionRepository formacionRepository, AlumnoRepository alumnoRepository) {
        this.formacionRepository = formacionRepository;
        this.alumnoRepository = alumnoRepository;
    }

   public List<Formacion> getFormacionesByAlumno(Long alumnoId) {
        return formacionRepository.findByAlumnoId(alumnoId);
    }

    @Transactional
    public void guardarFormacion(Long alumnoId, FormacionDto dto) {
        Alumno alumno = alumnoRepository.findById(alumnoId).orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
        Formacion formacion = new Formacion(dto.titulo(), dto.institucion(), dto.fechaInicio(), dto.fechaFin(), dto.descripcion(), alumno);
        formacionRepository.save(formacion);
    }

    @Transactional
    public void eliminarFormacion(Long id, Long alumnoId) {
        formacionRepository.deleteByIdAndAlumnoId(id, alumnoId);
    }

}
