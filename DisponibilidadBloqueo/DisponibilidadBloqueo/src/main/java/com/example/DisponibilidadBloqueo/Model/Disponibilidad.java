package com.example.DisponibilidadBloqueo.Model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "DISPO") // Asumiendo que DSIPO es la tabla de Disponibilidad
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Disponibilidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_dispo")
    private Long idDispo;

    // Llave Foránea Lógica
    @Column(name = "id_cancha", nullable = false)
    private Long idCancha; 

    private LocalDateTime fecha;
    
    @Column(name = "hora_inicio", nullable = false)
    private LocalDateTime horaInicio;
    
    @Column(name = "hora_fin", nullable = false)
    private LocalDateTime horaFin;
    
    // Indica si este slot pre-generado está "abierto" o no
    @Column(name = "es_disponible", nullable = false)
    private Boolean esDisponible = true;
}