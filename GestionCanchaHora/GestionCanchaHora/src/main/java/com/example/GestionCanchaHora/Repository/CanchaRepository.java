package com.example.GestionCanchaHora.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.GestionCanchaHora.Model.Cancha;

@Repository
public interface CanchaRepository extends JpaRepository<Cancha, Long> {}