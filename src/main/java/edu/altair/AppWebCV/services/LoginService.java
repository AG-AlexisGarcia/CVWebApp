package edu.altair.AppWebCV.services;

import org.springframework.stereotype.Service;

import edu.altair.AppWebCV.entities.Alumno;
import edu.altair.AppWebCV.repositories.AlumnoRepository;

@Service
public class LoginService {

    private final AlumnoRepository alumnoRepository;

    public LoginService(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    public Alumno validarCredenciales(String email, String password) {
        Alumno alumno = encontrarAlumnoPorEmail(email);
        if (alumno != null && alumno.getContrasena().equals(password)) {
            return alumno;
        }
        return null;
    }

    public Alumno encontrarAlumnoPorEmail(String email) {
        return alumnoRepository.findByEmail(email).orElse(null);
    }
}