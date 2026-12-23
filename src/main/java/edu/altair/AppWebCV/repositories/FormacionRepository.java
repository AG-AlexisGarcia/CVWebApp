package edu.altair.AppWebCV.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.altair.AppWebCV.entities.Formacion;
/**
 * Repositorio para la gestión de entidades Formacion.
 * FormacionRepository
 */
public interface FormacionRepository extends JpaRepository<Formacion, Long>{

   List<Formacion> findByAlumnoId(Long alumnoId);

   void deleteByIdAndAlumnoId(Long id, Long alumnoId);
    
}
