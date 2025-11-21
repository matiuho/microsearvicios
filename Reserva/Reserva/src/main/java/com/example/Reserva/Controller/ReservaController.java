package com.example.Reserva.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.BeanUtils;

import com.example.Reserva.Model.Reserva;
import com.example.Reserva.Service.ReservaService;
import com.example.Reserva.dto.ReservaRequestDTO;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    // Inyección de dependencias a través del constructor (Práctica recomendada)
    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    // --- MÉTODOS DE MANEJO DE RESERVAS ---

    /**
     * Crea una nueva reserva.
     * Endpoint: POST /api/v1/reservas
     */
    @PostMapping
    public ResponseEntity<Reserva> crearReserva(@RequestBody ReservaRequestDTO reservaDto) {
 
        Reserva reserva = new Reserva();

        // Copia las propiedades del DTO (ReservaRequestDTO) al Modelo (Reserva)
        BeanUtils.copyProperties(reservaDto, reserva); 
        
        try {
            // Llama al servicio para crear la reserva, incluyendo lógica de negocio o validaciones
            Reserva nuevaReserva = reservaService.crearReserva(reserva);
            
            // Retorna 201 Created con el objeto creado
            return ResponseEntity.status(201).body(nuevaReserva); 
            
        } catch (RuntimeException e) {
            // Manejo genérico de errores de negocio o validación (ej: disponibilidad, usuario inexistente)
            // Retorna 400 Bad Request
            System.err.println("Error al crear reserva: " + e.getMessage());
            return ResponseEntity.badRequest().body(null); 
        }
    }
    
    /**
     * Obtiene todas las reservas.
     * Endpoint: GET /api/v1/reservas
     */
    @GetMapping
    public ResponseEntity<List<Reserva>> obtenerTodas() {
        // Retorna 200 OK con la lista de reservas
        return ResponseEntity.ok(reservaService.buscarTodas());
    }
    
    /**
     * Obtiene una reserva por su ID.
     * Endpoint: GET /api/v1/reservas/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Reserva> obtenerPorId(@PathVariable Long id) {
        return reservaService.buscarPorId(id)
                // Si el Optional contiene la reserva, retorna 200 OK
                .map(ResponseEntity::ok)
                // Si está vacío (no encontrado), retorna 404 Not Found
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    // NOTA: Aquí irían los métodos PUT/PATCH (actualizar) y DELETE (eliminar)
}