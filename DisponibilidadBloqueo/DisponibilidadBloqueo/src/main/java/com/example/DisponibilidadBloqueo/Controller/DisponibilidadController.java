package com.example.DisponibilidadBloqueo.Controller;




import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.DisponibilidadBloqueo.Service.DisponibilidadService;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/disponibilidad")
public class DisponibilidadController {

    private final DisponibilidadService disponibilidadService;

    public DisponibilidadController(DisponibilidadService disponibilidadService) {
        this.disponibilidadService = disponibilidadService;
    }

    // --- ENDPOINT CRUCIAL PARA LA COMUNICACIÓN ---
    
    @GetMapping("/check")
    public ResponseEntity<Boolean> checkAvailability(
        @RequestParam Long idCancha,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) 
    {
        boolean isAvailable = disponibilidadService.verificarDisponibilidad(idCancha, inicio, fin);
        
        // Devuelve true si está disponible, false si está ocupado o bloqueado
        return ResponseEntity.ok(isAvailable);
    }
    
    // ... otros endpoints para crear bloqueos, etc.
}