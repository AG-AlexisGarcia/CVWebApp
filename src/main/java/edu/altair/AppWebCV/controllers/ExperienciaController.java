package edu.altair.AppWebCV.controllers;

import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import edu.altair.AppWebCV.dtos.ExperienciaDto;
import edu.altair.AppWebCV.entities.Alumno;
import edu.altair.AppWebCV.entities.Experiencia;
import edu.altair.AppWebCV.services.ExperienciaService;
import jakarta.servlet.http.HttpSession;
/**
 * Controlador para gestionar las experiencias laborales de los alumnos.
 * ExperienciaController
 */
@Controller
public class ExperienciaController {



    private final ExperienciaService experienciaService;

    public ExperienciaController(ExperienciaService experienciaService) {
        this.experienciaService = experienciaService;
    }

    @GetMapping("/experiencia")
    public String mostrarExperiencia(HttpSession session, Model model) {
        Alumno alumno = (Alumno) session.getAttribute("alumno");
        if (alumno == null) {
            return "redirect:/login";
        }
        List<Experiencia> experiencias = experienciaService.getExperienciasByAlumno(alumno.getId());
        model.addAttribute("experiencias", experiencias);
        return "experiencia";
    }

    @PostMapping("/experiencia")
    public String guardarExperiencia(@ModelAttribute ExperienciaDto dto, HttpSession session) {
        Alumno alumno = (Alumno) session.getAttribute("alumno");
        if (alumno == null) {
            return "redirect:/login";
        }
        experienciaService.guardarExperiencia(alumno.getId(), dto);
        
        return "redirect:/experiencia";
    }

    @PostMapping("/experiencia/eliminar/{id}")
    public String eliminarExperiencia(@PathVariable Long id, HttpSession session) {
        Alumno alumno = (Alumno) session.getAttribute("alumno");
        if (alumno == null) {
            return "redirect:/login";
        }
        experienciaService.eliminarExperiencia(id, alumno.getId());
        return "redirect:/experiencia";
    }



}