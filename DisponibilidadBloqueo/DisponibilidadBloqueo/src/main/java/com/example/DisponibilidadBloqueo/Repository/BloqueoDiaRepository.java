package com.example.DisponibilidadBloqueo.Repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.DisponibilidadBloqueo.Model.BloqueoDia;

@Repository
public interface BloqueoDiaRepository extends JpaRepository<BloqueoDia, Long> {
    
    // Método para buscar si un día de la semana está bloqueado
    List<BloqueoDia> findByIdCanchaAndIdDia(Long idCancha, Long idDia);
}