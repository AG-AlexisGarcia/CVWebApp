package edu.altair.AppWebCV.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import edu.altair.AppWebCV.dtos.LoginDto;
import edu.altair.AppWebCV.entities.Alumno;
import edu.altair.AppWebCV.services.LoginService;
import jakarta.servlet.http.HttpSession;

/**
 * Controlador para gestionar el inicio de sesión de los alumnos.
 * LoginController
 */
@Controller
public class LoginController {


    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/login")
    public String mostrarLogin(Model model){
        model.addAttribute("logAlumno", new LoginDto());
        return "login";
    }

    @PostMapping("/login")
    public String procesarLogin(@ModelAttribute("logAlumno") LoginDto loginDto, Model model, HttpSession session) {
        Alumno alumno = loginService.validarCredenciales(loginDto.getEmail(), loginDto.getContrasena());
        if (alumno != null) {
            session.setAttribute("alumno", alumno);
            return "redirect:/perfil";
        } else {
            model.addAttribute("error", "Credenciales inválidas");
            return "login";
        }
    }

}