package com.example.UserAuth.Controller; 
// El paquete debe ser el de tu microservicio USERAUTH

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.UserAuth.dto.UsuarioResponseDTO;
import com.example.UserAuth.Model.Usuario; // ⬅️ Necesitas el modelo para la conversión
import com.example.UserAuth.Service.UsuarioService; // ⬅️ Usar el servicio que definiste

import java.util.Optional;
import org.springframework.beans.BeanUtils; // ⬅️ Para copiar propiedades de Modelo a DTO

@RestController
// Ruta base: /api/v1/users (COINCIDE con el Feign Client)
@RequestMapping("/api/v1/users") 
public class UserController {

    private final UsuarioService usuarioService;

    public UserController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Obtiene los detalles de un usuario por ID.
     * Endpoint: GET /api/v1/users/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> getUsuarioDetails(@PathVariable Long id) {
        
        // 1. Llamamos al método definido en tu servicio: buscarPorId
        Optional<Usuario> usuarioOptional = usuarioService.buscarPorId(id); 

        if (usuarioOptional.isPresent()) {
            Usuario usuario = usuarioOptional.get();
            
            // 2. Convertimos el Modelo (Usuario) al DTO de Respuesta (UsuarioResponseDTO)
            UsuarioResponseDTO userDetails = new UsuarioResponseDTO();
            // Esto copia los campos con el mismo nombre (ej. idUsuario, nombre, apellido)
            BeanUtils.copyProperties(usuario, userDetails); 
            
            // Retorna 200 OK
            return ResponseEntity.ok(userDetails);
            
        } else {
            // Retorna 404 Not Found si el usuario no existe.
            return ResponseEntity.notFound().build();
        }
    }
    
    // Aquí irían otros endpoints (ej. POST /api/v1/users para crear usuario)
}