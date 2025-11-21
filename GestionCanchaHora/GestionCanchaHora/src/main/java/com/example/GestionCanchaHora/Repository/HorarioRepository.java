package com.example.GestionCanchaHora.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.GestionCanchaHora.Model.Horario;

@Repository
public interface HorarioRepository extends JpaRepository<Horario, Long> {}