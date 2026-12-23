package edu.altair.AppWebCV.dtos;

import java.time.LocalDate;

public record PerfilDto ( 
    String nombre, 
    String apellidos, 
    LocalDate fechaNacimiento, 
    String localidad, 
    String dni, 
    String email, 
    String telefono, 
    String sobreMi, 
    String portfolio )
    {}

