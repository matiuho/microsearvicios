package com.example.Reserva.Repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Reserva.Model.Reserva;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}