package com.example.UserAuth.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.UserAuth.Model.Usuario;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Método de búsqueda personalizado que usaremos para el login o validación
    Optional<Usuario> findByEmail(String email);
}