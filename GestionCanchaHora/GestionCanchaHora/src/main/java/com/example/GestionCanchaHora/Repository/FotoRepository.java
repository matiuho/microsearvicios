package com.example.GestionCanchaHora.Repository;




import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.GestionCanchaHora.Model.Foto;

@Repository
public interface FotoRepository extends JpaRepository<Foto, Long> {}