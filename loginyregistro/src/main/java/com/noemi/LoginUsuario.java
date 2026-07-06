package com.loginyregistro.modelos;

import jakarta.validation.constraints.NotBlank;

public class LoginUsuario {
    @NotBlank(message="El nombre de usuario es obligatorio.")
    private String loginNombreUsuario;
    
    @NotBlank(message="La contraseña es obligatoria.")
    private String loginContrasena;

    public LoginUsuario() {}
    public String getLoginNombreUsuario() { return loginNombreUsuario; }
    public void setLoginNombreUsuario(String loginNombreUsuario) { this.loginNombreUsuario = loginNombreUsuario; }
    public String getLoginContrasena() { return loginContrasena; }
    public void setLoginContrasena(String loginContrasena) { this.loginContrasena = loginContrasena; }
}