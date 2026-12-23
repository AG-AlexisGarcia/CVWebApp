package edu.altair.AppWebCV.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import edu.altair.AppWebCV.dtos.CurriculumDto;
import edu.altair.AppWebCV.entities.Alumno;
import edu.altair.AppWebCV.services.CurriculumService;
import jakarta.servlet.http.HttpSession;
/**
 * Controlador para gestionar el currículum de los alumnos.
 * CurriculumController
 */
@Controller
public class CurriculumController {

    private final CurriculumService curriculumService;

    public CurriculumController(CurriculumService curriculumService) {
        this.curriculumService = curriculumService;
    }

    @GetMapping("/revision")
    public String revision(HttpSession session, Model model) {
        Alumno alumno = (Alumno) session.getAttribute("alumno");
        if (alumno == null) {
            return "redirect:/login";
        }
        CurriculumDto cv = curriculumService.obtenerCurriculum(alumno.getId());
        model.addAttribute("curriculum", cv);
        return "revision";
    }
}
