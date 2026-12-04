package com.example.veterinaria.service;

import com.example.veterinaria.model.Usuario;
import com.example.veterinaria.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired private UsuarioRepository usuarios;

    // El "username" del formulario es el correo guardado en la tabla usuario.
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarios.findByCorreo(username).orElse(null);
        // El perfil de recepcion no tiene clave, por eso no puede iniciar sesion.
        if (usuario == null || usuario.getPasswordHash() == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }
        return User.withUsername(usuario.getCorreo())
                .password(usuario.getPasswordHash())
                .roles(usuario.getRol()) // ADMIN pasa a ser ROLE_ADMIN
                .build();
    }
}
