package com.example.Reserva.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

// Eliminamos las importaciones de LocalDateTime y DateTimeFormat

// El nombre 'DISPONIBILIDAD-SERVICE' parece ser el correcto.
@FeignClient(name = "DISPONIBILIDAD-SERVICE") 
public interface DisponibilidadClient {

    @GetMapping("/api/v1/disponibilidad/check")
    Boolean checkAvailability(
        @RequestParam("idCancha") Long idCancha,
        // ➡️ CAMBIO: Pasamos 'inicio' y 'fin' como String, con el formato ISO ya construido.
        @RequestParam("inicio") String inicioDateTimeISO, 
        @RequestParam("fin") String finDateTimeISO
    );
}