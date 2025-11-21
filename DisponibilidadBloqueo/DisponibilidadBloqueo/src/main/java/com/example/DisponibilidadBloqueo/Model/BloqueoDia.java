package com.example.DisponibilidadBloqueo.Model;

import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "DIA_BLOQUEAR")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BloqueoDia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_bloqueo_dia")
    private Long idBloqueoDia;

    // Llave Foránea Lógica (consulta externa)
    @Column(name = "id_cancha", nullable = false)
    private Long idCancha; 
    
    // Llave Foránea Lógica (al microservicio GestionCanchaHora/DIAS)
    @Column(name = "id_dia", nullable = false)
    private Long idDia; 
    
    @Column(name = "motivo")
    private String motivo;
}