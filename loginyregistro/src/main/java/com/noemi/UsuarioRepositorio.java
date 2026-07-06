package com.loginyregistro.repositorios;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.loginyregistro.modelos.Usuario;

@Repository
public interface UsuarioRepositorio extends CrudRepository<Usuario, Long> {
    <Usuario> Optional<Usuario> findByNombreUsuario(String nombreUsuario);
}