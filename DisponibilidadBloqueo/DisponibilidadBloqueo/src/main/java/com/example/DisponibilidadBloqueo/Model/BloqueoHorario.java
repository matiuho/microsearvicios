package com.example.DisponibilidadBloqueo.Model;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "BLOQUEAR")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BloqueoHorario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_bloqueo_horario")
    private Long idBloqueoHorario;

    // Llave Foránea Lógica
    @Column(name = "id_cancha", nullable = false)
    private Long idCancha; 
    
    private LocalDateTime fecha;
    
    @Column(name = "hora_inicio", nullable = false)
    private LocalDateTime horaInicio;
    
    @Column(name = "hora_fin", nullable = false)
    private LocalDateTime horaFin;
    
    private String motivo;
}