package edu.altair.AppWebCV.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.altair.AppWebCV.entities.Alumno;


@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {

Optional<Alumno> findByEmail(String email);
    
}
