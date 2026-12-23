package edu.altair.AppWebCV.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.altair.AppWebCV.dtos.AptitudDto;
import edu.altair.AppWebCV.entities.Alumno;
import edu.altair.AppWebCV.entities.Aptitud;
import edu.altair.AppWebCV.repositories.AlumnoRepository;
import edu.altair.AppWebCV.repositories.AptitudRepository;

@Service
public class AptitudService {

    private final AptitudRepository aptitudRepository;
    private final AlumnoRepository alumnoRepository;

    public AptitudService(AptitudRepository aptitudRepository, AlumnoRepository alumnoRepository) {
        this.aptitudRepository = aptitudRepository;
        this.alumnoRepository = alumnoRepository;
    }

   public List<Aptitud> getAptitudesByAlumno(Long alumnoId) {
        return aptitudRepository.findByAlumnoId(alumnoId);
    }

    @Transactional
    public void guardarAptitud(Long alumnoId, AptitudDto dto) {
        Alumno alumno = alumnoRepository.findById(alumnoId).orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
        Aptitud aptitud = new Aptitud(dto.nombre(), dto.nivel(), alumno);
        aptitudRepository.save(aptitud);
    }

    @Transactional
    public void eliminarAptitud(Long id, Long alumnoId) {
        aptitudRepository.deleteByIdAndAlumnoId(id, alumnoId);
    }

}

