package com.example.Reserva.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Reserva.Model.Estado;

@Repository
public interface EstadoRepository extends JpaRepository<Estado, Long> {}