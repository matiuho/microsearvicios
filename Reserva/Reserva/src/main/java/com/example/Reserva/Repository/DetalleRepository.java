package com.example.Reserva.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Reserva.Model.Detalle;

@Repository
public interface DetalleRepository extends JpaRepository<Detalle, Long> {}