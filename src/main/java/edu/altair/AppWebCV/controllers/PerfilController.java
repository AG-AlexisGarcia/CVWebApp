package edu.altair.AppWebCV.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import edu.altair.AppWebCV.dtos.PerfilDto;
import edu.altair.AppWebCV.entities.Alumno;
import edu.altair.AppWebCV.services.PerfilService;
import jakarta.servlet.http.HttpSession;

/**
 * Controlador para gestionar el perfil de los alumnos.
 * PerfilController
 */
@Controller
public class PerfilController {

    private final PerfilService perfilService;

    public PerfilController(PerfilService perfilService) {
        this.perfilService = perfilService;
    }

@GetMapping("/perfil")
    public String mostrarPerfil(HttpSession session, Model model) {
        Alumno alumno = (Alumno) session.getAttribute("alumno");
        if (alumno == null) {
            return "redirect:/login";
        }
        model.addAttribute("alumno", alumno);
        return "perfil";
    }

@PostMapping("/perfil")
    public String actualizarPerfil(@ModelAttribute("alumno") PerfilDto perfilDto, HttpSession session) {
        Alumno alumno = (Alumno) session.getAttribute("alumno");
        if (alumno == null) {
            return "redirect:/login";
        }
        Alumno alumnoActualizado = perfilService.actualizarPerfil(alumno.getId(), perfilDto);
        session.setAttribute("alumno", alumnoActualizado);
        return "redirect:/perfil";
    }
}