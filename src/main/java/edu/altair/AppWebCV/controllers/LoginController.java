package edu.altair.AppWebCV.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import edu.altair.AppWebCV.services.LoginService;
@Controller
public class LoginController {


    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/login")
    public String MostrarLogin(){
        
        return "login";
    }

    
}
