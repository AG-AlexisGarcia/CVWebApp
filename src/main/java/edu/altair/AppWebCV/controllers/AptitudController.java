package edu.altair.AppWebCV.controllers;




import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import edu.altair.AppWebCV.dtos.AptitudDto;
import edu.altair.AppWebCV.entities.Alumno;
import edu.altair.AppWebCV.entities.Aptitud;
import edu.altair.AppWebCV.services.AptitudService;
import jakarta.servlet.http.HttpSession;
/**
 * Controlador para gestionar las aptitudes de los alumnos.
 * AptitudController
 */
@Controller
public class AptitudController {



    private final AptitudService aptitudService;

    public AptitudController(AptitudService aptitudService) {
        this.aptitudService = aptitudService;
    }

    @GetMapping("/aptitud")
    public String mostrarAptitud(HttpSession session, Model model) {
        Alumno alumno = (Alumno) session.getAttribute("alumno");
        if (alumno == null) {
            return "redirect:/login";
        }
        List<Aptitud> aptitudes = aptitudService.getAptitudesByAlumno(alumno.getId());
        model.addAttribute("aptitudes", aptitudes);
        return "aptitud";
    }

    @PostMapping("/aptitud")
    public String guardarAptitud(@ModelAttribute AptitudDto dto, HttpSession session) {
        Alumno alumno = (Alumno) session.getAttribute("alumno");
        if (alumno == null) {
            return "redirect:/login";
        }
        aptitudService.guardarAptitud(alumno.getId(), dto);
        
        return "redirect:/aptitud";
    }

    @PostMapping("/aptitud/eliminar/{id}")
    public String eliminarAptitud(@PathVariable Long id, HttpSession session) {
        Alumno alumno = (Alumno) session.getAttribute("alumno");
        if (alumno == null) {
            return "redirect:/login";
        }
        aptitudService.eliminarAptitud(id, alumno.getId());
        return "redirect:/aptitud";
    }

    

}