package edu.altair.AppWebCV.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import edu.altair.AppWebCV.dtos.FormacionDto;
import edu.altair.AppWebCV.entities.Alumno;
import edu.altair.AppWebCV.entities.Formacion;
import edu.altair.AppWebCV.services.FormacionService;
import jakarta.servlet.http.HttpSession;
/**
 * Controlador para gestionar las formaciones de los alumnos.
 * FormacionController
 */
@Controller
public class FormacionController {



    private final FormacionService formacionService;

    public FormacionController(FormacionService formacionService) {
        this.formacionService = formacionService;
    }

    @GetMapping("/formacion")
    public String mostrarFormacion(HttpSession session, Model model) {
        Alumno alumno = (Alumno) session.getAttribute("alumno");
        if (alumno == null) {
            return "redirect:/login";
        }
        List<Formacion> formaciones = formacionService.getFormacionesByAlumno(alumno.getId());
        model.addAttribute("formaciones", formaciones);
        return "formacion";
    }

    @PostMapping("/formacion")
    public String guardarFormacion(@ModelAttribute FormacionDto dto, HttpSession session) {
        Alumno alumno = (Alumno) session.getAttribute("alumno");
        if (alumno == null) {
            return "redirect:/login";
        }
        formacionService.guardarFormacion(alumno.getId(), dto);
        
        return "redirect:/formacion";
    }

    @PostMapping("/formacion/eliminar/{id}")
    public String eliminarFormacion(@PathVariable Long id, HttpSession session) {
        Alumno alumno = (Alumno) session.getAttribute("alumno");
        if (alumno == null) {
            return "redirect:/login";
        }
        formacionService.eliminarFormacion(id, alumno.getId());
        return "redirect:/formacion";
    }

    

}