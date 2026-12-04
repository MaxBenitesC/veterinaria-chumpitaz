package com.example.veterinaria.formulario;

// Datos JSON que recibe POST /api/auth/login.
public class LoginFormulario {
    private String username;
    private String password;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
