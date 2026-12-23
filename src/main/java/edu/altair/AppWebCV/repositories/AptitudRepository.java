package edu.altair.AppWebCV.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.altair.AppWebCV.entities.Aptitud;

public interface AptitudRepository extends JpaRepository<Aptitud, Long>{

   List<Aptitud> findByAlumnoId(Long alumnoId);

   void deleteByIdAndAlumnoId(Long id, Long alumnoId);
    
}
