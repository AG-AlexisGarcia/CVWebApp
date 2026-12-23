package edu.altair.AppWebCV.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.altair.AppWebCV.entities.Experiencia;

/**
 * Repositorio para la gestión de entidades Experiencia.
 * ExperienciaRepository
 */
public interface ExperienciaRepository extends JpaRepository<Experiencia, Long>{

   List<Experiencia> findByAlumnoId(Long alumnoId);

   void deleteByIdAndAlumnoId(Long id, Long alumnoId);
    
}
