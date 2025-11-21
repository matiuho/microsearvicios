package com.example.DisponibilidadBloqueo.Service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.DisponibilidadBloqueo.Model.BloqueoHorario;
import com.example.DisponibilidadBloqueo.Repository.BloqueoDiaRepository;
import com.example.DisponibilidadBloqueo.Repository.BloqueoHorarioRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.time.DayOfWeek;
import java.util.Calendar;

@Service
public class DisponibilidadService {

    private final BloqueoHorarioRepository bloqueoHorarioRepository;
    private final BloqueoDiaRepository bloqueoDiaRepository;
    // NOTA: Para un sistema completo, aquí se inyectarían Feign Clients a 'Reserva' 
    // y 'GestionCanchaHora' para validar disponibilidad y horarios base.

    public DisponibilidadService(BloqueoHorarioRepository bloqueoHorarioRepository, BloqueoDiaRepository bloqueoDiaRepository) {
        this.bloqueoHorarioRepository = bloqueoHorarioRepository;
        this.bloqueoDiaRepository = bloqueoDiaRepository;
    }

    /**
     * Lógica principal para determinar si un slot de tiempo está disponible.
     * Esta función será llamada por el microservicio Reserva.
     */
    @Transactional(readOnly = true)
    public boolean verificarDisponibilidad(Long idCancha, LocalDateTime inicio, LocalDateTime fin) {
        
        // 1. Verificar Bloqueo por Día de la Semana
        // NOTA: Se necesita un Feign Client para mapear DayOfWeek a id_dia del servicio GestionCanchaHora.
        // Por ahora, asumiremos que id_dia se obtiene de alguna manera.
        // int diaSemanaNumerico = inicio.getDayOfWeek().getValue(); // 1=Lunes, 7=Domingo
        // List<BloqueoDia> bloqueosDia = bloqueoDiaRepository.findByIdCanchaAndIdDia(idCancha, (long)diaSemanaNumerico);
        // if (!bloqueosDia.isEmpty()) return false;

        // 2. Verificar Bloqueos Específicos por Horario
        // Busca cualquier bloqueo en la tabla BLOQUEAR que se solape con el período de la reserva.
        List<BloqueoHorario> bloqueosEspecificos = 
            bloqueoHorarioRepository.findByIdCanchaAndHoraInicioBeforeAndHoraFinAfter(
                idCancha, 
                fin, 
                inicio
            );
        
        if (!bloqueosEspecificos.isEmpty()) {
            return false; // El horario está bloqueado por una excepción (ej: mantenimiento)
        }
        
        // 3. Verificar Solapamiento con Reservas Existentes (CRUCIAL)
        // **Este paso requiere un Feign Client para llamar al microservicio Reserva**
        // y buscar todas las reservas que se solapen con el periodo 'inicio' y 'fin'.
        // Si hay reservas solapadas confirmadas, return false.
        
        // Si pasa todas las pruebas, está disponible.
        return true;
    }
}