package edu.altair.AppWebCV.services;

import org.springframework.stereotype.Service;

import edu.altair.AppWebCV.dtos.PerfilDto;
import edu.altair.AppWebCV.entities.Alumno;
import edu.altair.AppWebCV.repositories.AlumnoRepository;
import jakarta.transaction.Transactional;

@Service
public class PerfilService {

    private final AlumnoRepository alumnoRepository;

    public PerfilService(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }
    @Transactional
    public Alumno actualizarPerfil(Long id, PerfilDto perfilDto) {
        Alumno alumno = alumnoRepository.findById(id).orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
        
        
        alumno.setNombre(perfilDto.nombre());
        alumno.setApellidos(perfilDto.apellidos());
        alumno.setFechaNacimiento(perfilDto.fechaNacimiento());
        alumno.setLocalidad(perfilDto.localidad());
        alumno.setDni(perfilDto.dni());
        alumno.setEmail(perfilDto.email());
        alumno.setTelefono(perfilDto.telefono());
        alumno.setSobreMi(perfilDto.sobreMi());
        alumno.setPortfolio(perfilDto.portfolio());

        return alumnoRepository.save(alumno);
    }

}
