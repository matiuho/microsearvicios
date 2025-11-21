package com.example.DisponibilidadBloqueo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.DisponibilidadBloqueo.Model.BloqueoHorario;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BloqueoHorarioRepository extends JpaRepository<BloqueoHorario, Long> {

    // Método para encontrar cualquier bloqueo que se solape con un período dado.
    List<BloqueoHorario> findByIdCanchaAndHoraInicioBeforeAndHoraFinAfter(
        Long idCancha, LocalDateTime horaFin, LocalDateTime horaInicio);
}