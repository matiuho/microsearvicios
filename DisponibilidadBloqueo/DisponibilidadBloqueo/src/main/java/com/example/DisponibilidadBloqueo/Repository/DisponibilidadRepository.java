package com.example.DisponibilidadBloqueo.Repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.DisponibilidadBloqueo.Model.Disponibilidad;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface DisponibilidadRepository extends JpaRepository<Disponibilidad, Long> {
    
    // Método clave para buscar slots disponibles para una cancha y un periodo de tiempo
    List<Disponibilidad> findByIdCanchaAndHoraInicioBetween(
        Long idCancha, LocalDateTime inicio, LocalDateTime fin);
}