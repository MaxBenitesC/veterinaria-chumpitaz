package com.example.veterinaria.repository;

import com.example.veterinaria.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Busca al usuario por su correo para el login.
    Optional<Usuario> findByCorreo(String correo);
    // Primer usuario con el rol indicado; se usa como gestor de la cita.
    Optional<Usuario> findFirstByRolOrderByIdUsuarioAsc(String rol);
}