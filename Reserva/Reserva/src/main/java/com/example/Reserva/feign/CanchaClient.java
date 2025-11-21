package com.example.Reserva.feign;



import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.Reserva.dto.CanchaDTO;

// El valor "GestionCanchaHora" debe coincidir con el spring.application.name
// que configuraste para el microservicio de gestión de canchas.
@FeignClient(name = "CANCHA-SERVICE") 
public interface CanchaClient {

    // Esta firma mapea a: GET http://GestionCanchaHora/api/v1/canchas/{id}
    @GetMapping("/api/v1/canchas/{id}")
    CanchaDTO getCanchaDetails(@PathVariable("id") Long id);
}