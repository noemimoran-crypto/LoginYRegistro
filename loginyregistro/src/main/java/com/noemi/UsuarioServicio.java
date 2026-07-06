package com.loginyregistro.servicios;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.loginyregistro.modelos.Usuario;

@Service
public class UsuarioServicio<Usuario> {
    
    @Autowired
    private UsuarioRepositorio repo;
    
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public Usuario registrar(Usuario nuevoUsuario, BindingResult result) {
        // Validar si el usuario ya existe
        Optional<Usuario> posibleUsuario = repo.findByNombreUsuario(nuevoUsuario.getNombreUsuario());
        if(posibleUsuario.isPresent()) {
            result.rejectValue("nombreUsuario", "Matches", "El nombre de usuario ya esta en uso.");
        }
     
        if(!nuevoUsuario.getContrasena().equals(nuevoUsuario.getConfirmacionContrasena())) {
            result.rejectValue("confirmacionContrasena", "Matches", "Las contrasenas no coinciden.");
        }
        if(result.hasErrors()) {
            return null;
        }
       
        String hashed = encoder.encode(nuevoUsuario.getContrasena());
        nuevoUsuario.setContrasena(hashed);
        return repo.save(nuevoUsuario);
    }

    public Usuario login(LoginUsuario nuevoLogin, BindingResult result) {
        Optional<Usuario> posibleUsuario = repo.findByNombreUsuario(nuevoLogin.getLoginNombreUsuario());
        if(!posibleUsuario.isPresent()) {
            result.rejectValue("loginContrasena", "Matches", "Credenciales invalidas.");
            return null;
        }
        Usuario usuario = posibleUsuario.get();
     
        if(!encoder.matches(nuevoLogin.getLoginContrasena(), usuario.getContrasena())) {
            result.rejectValue("loginContrasena", "Matches", "Credenciales invalidas.");
            return null;
        }
        return usuario;
    }
}