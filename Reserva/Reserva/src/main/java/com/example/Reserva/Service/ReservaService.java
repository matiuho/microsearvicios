package com.example.Reserva.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.Reserva.Model.Reserva;
import com.example.Reserva.Repository.ReservaRepository;
import com.example.Reserva.dto.CanchaDTO;
import com.example.Reserva.dto.UsuarioDTO;
import com.example.Reserva.feign.CanchaClient;
import com.example.Reserva.feign.DisponibilidadClient;
import com.example.Reserva.feign.UserAuthClient;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final UserAuthClient userAuthClient; 
    private final CanchaClient canchaClient; 
    private final DisponibilidadClient disponibilidadClient; 

    // Constructor con Inyección de Dependencias
    public ReservaService(ReservaRepository reservaRepository, UserAuthClient userAuthClient, CanchaClient canchaClient, DisponibilidadClient disponibilidadClient) {
        this.reservaRepository = reservaRepository;
        this.userAuthClient = userAuthClient;
        this.canchaClient = canchaClient;
        this.disponibilidadClient = disponibilidadClient;
    }

    /**
     * Lógica de creación de reserva con validaciones de microservicios.
     */
    @Transactional
    public Reserva crearReserva(Reserva reserva) {
        
        // --- 1. VALIDACIÓN EXTERNA: Usuario ---
        UsuarioDTO userDetails = userAuthClient.getUsuarioDetails(reserva.getIdUsuario());
        if (userDetails == null) {
            throw new RuntimeException("Error: Usuario con ID " + reserva.getIdUsuario() + " no existe.");
        }
        
        // --- 2. VALIDACIÓN EXTERNA: Cancha y obtención de precio ---
        CanchaDTO canchaDetails = canchaClient.getCanchaDetails(reserva.getIdCancha()); 
        if (canchaDetails == null) {
            throw new RuntimeException("Error: La cancha con ID " + reserva.getIdCancha() + " no existe.");
        }
        
        // --- 3. CONSTRUCCIÓN DEL FORMATO ISO PARA FEIGN ---
        try {
            // Aseguramos el formato YYYY-MM-DD
            String fechaISO = reserva.getFecha().toLocalDate().toString(); 
            // Aseguramos el formato HH:MM:SS
            String horaInicioISO = reserva.getHoraInicio().toLocalTime().toString();
            String horaFinISO = reserva.getHoraFin().toLocalTime().toString();

            // ➡️ CONCATENACIÓN: Formato ISO 8601 esperado por el controlador remoto
            String inicioCompletoISO = fechaISO + "T" + horaInicioISO;
            String finCompletoISO = fechaISO + "T" + horaFinISO;
            
            // --- 4. VALIDACIÓN EXTERNA CRÍTICA: Disponibilidad ---
            Boolean isAvailable = disponibilidadClient.checkAvailability(
                reserva.getIdCancha(), 
                inicioCompletoISO, 
                finCompletoISO 
            ); 

            if (isAvailable == null || !isAvailable) {
                throw new RuntimeException("Error: La cancha no está disponible en el horario solicitado.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error interno al construir la hora de la reserva: " + e.getMessage());
        }
        
        // --- 5. LÓGICA DE NEGOCIO Y CÁLCULO ---
        // ... (Aquí puedes agregar lógica para calcular el precio final, etc.)
        
        // --- 6. GUARDAR ---
        return reservaRepository.save(reserva);
    }
    
    // ==============================================================================
    // ➡️ MÉTODOS DE BÚSQUEDA FALTANTES (CAUSA DEL ERROR EN EL CONTROLLER) ⬅️
    // ==============================================================================
    
    /**
     * Busca y retorna todas las reservas.
     */
    public List<Reserva> buscarTodas() {
        return reservaRepository.findAll();
    }
    
    /**
     * Busca una reserva por su ID.
     */
    public Optional<Reserva> buscarPorId(Long id) {
        return reservaRepository.findById(id);
    }
}