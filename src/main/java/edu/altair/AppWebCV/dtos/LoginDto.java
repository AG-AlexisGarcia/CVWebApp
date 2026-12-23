package edu.altair.AppWebCV.dtos;

/**
 * Record que representa los datos de inicio de sesión.
 * LoginDto
 */
public class LoginDto {  
    
    private String email;
    private String contrasena;

    // Getters and setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasena() {
        return contrasena;
    }
    
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
