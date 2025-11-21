package com.example.GestionCanchaHora.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.GestionCanchaHora.Model.Dia;

@Repository
public interface DiaRepository extends JpaRepository<Dia, Long> {}