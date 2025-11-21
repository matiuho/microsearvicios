package com.example.GestionCanchaHora.Model;



import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "CANCHAS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cancha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cancha")
    private Long idCancha;

    @Column(nullable = false)
    private String nombre;

    @Column(name = "precio_hora", nullable = false)
    private Double precioHora;
    
    // NOTA: Se asume que las llaves foráneas a Fotos y Horario serán manejadas por la otra entidad 
    // o con mapeos de OneToMany/ManyToMany.
    
    // Relación One-to-Many con Fotos
    @OneToMany(mappedBy = "cancha", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Foto> fotos;
    
    // Relación One-to-Many con Horario (Horarios genéricos de apertura)
    @OneToMany(mappedBy = "cancha", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Horario> horarios;
}