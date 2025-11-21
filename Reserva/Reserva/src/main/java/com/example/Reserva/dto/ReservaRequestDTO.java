package com.example.Reserva.dto;

import lombok.Data;
import java.time.LocalDate; // ⬅️ Nuevo Import
import java.time.LocalTime; // ⬅️ Nuevo Import
// import java.time.LocalDateTime; // ⬅️ Eliminado

@Data
public class ReservaRequestDTO {
    
    private Long idUsuario; 
    private Long idCancha;  
    
    // CORRECCIÓN 1: Devolver a LocalDate, ya que solo recibe la fecha del JSON
    private LocalDate fecha; 
    
    // CORRECCIÓN 2: Devolver a LocalTime, ya que solo recibe la hora del JSON
    private LocalTime horaInicio; 
    
    // CORRECCIÓN 3: Devolver a LocalTime
    private LocalTime horaFin;
    
    private Double valor;

}