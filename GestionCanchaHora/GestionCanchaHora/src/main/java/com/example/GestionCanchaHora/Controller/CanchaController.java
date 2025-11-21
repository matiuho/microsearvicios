package com.example.GestionCanchaHora.Controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.GestionCanchaHora.DTO.CanchaResponseDTO;
import com.example.GestionCanchaHora.Service.CanchaService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/canchas")
public class CanchaController {

    private final CanchaService canchaService;

    public CanchaController(CanchaService canchaService) {
        this.canchaService = canchaService;
    }

    // --- ENDPOINT CRUCIAL PARA LA COMUNICACIÓN (Consultar datos de Cancha) ---
    
    @GetMapping("/{id}")
    public ResponseEntity<CanchaResponseDTO> getCanchaById(@PathVariable Long id) {
        return canchaService.findCanchaById(id)
                .map(ResponseEntity::ok) // 200 OK con el DTO
                .orElseGet(() -> ResponseEntity.notFound().build()); // 404 Not Found
    }
    
    // --- Otros Endpoints ---
    
    @GetMapping
    public ResponseEntity<List<CanchaResponseDTO>> getAllCanchas() {
        return ResponseEntity.ok(canchaService.findAllCanchas());
    }
    
    // NOTA: Para el POST/PUT de Canchas, se necesitaría un DTO de Request 
    // que mapee correctamente las fotos y horarios.
}