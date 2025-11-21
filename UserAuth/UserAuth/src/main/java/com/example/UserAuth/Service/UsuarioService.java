package com.example.UserAuth.Service;



import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.UserAuth.Model.Usuario;
import com.example.UserAuth.Repository.UsuarioRepository;

import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    
    // Método para guardar un nuevo usuario
    @Transactional
    public Usuario crearUsuario(Usuario usuario) {
        // NOTA: Aquí se debería HASHEAR la contraseña antes de guardar.
        // Ejemplo: usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return usuarioRepository.save(usuario);
    }

    // Método que usará el Controlador para exponer el detalle de un usuario
    // y que será consumido por otros microservicios (como Reserva)
    @Transactional(readOnly = true) // Solo para lectura
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }
    
}