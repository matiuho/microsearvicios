package com.example.Reserva.Model;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "RESERVAS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reserva")
    private Long idReserva;


    @Column(name = "id_usuario", nullable = false)
    private Long idUsuario;


    @Column(name = "id_cancha", nullable = false)
    private Long idCancha; 


    private LocalDateTime fecha;
    
    @Column(name = "hora_inicio")
    private LocalDateTime horaInicio;
    
    @Column(name = "hora_fin")
    private LocalDateTime horaFin;

    private Double valor;
    
    // Relación Many-to-One con ESTADO (LLAVE FORÁNEA FÍSICA)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_estado", referencedColumnName = "id_estado", nullable = false)
    private Estado estado;
    

}