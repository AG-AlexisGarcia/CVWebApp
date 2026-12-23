package edu.altair.AppWebCV.dtos;

import java.time.LocalDate;
/**
 * Record que representa los datos del perfil de un alumno.
 * PerfilDto
 * @param nombre
 * @param apellidos
 * @param fechaNacimiento
 * @param localidad
 * @param dni
 * @param email
 * @param telefono
 * @param sobreMi
 * @param portfolio
 */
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

