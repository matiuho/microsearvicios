package com.example.Reserva.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.Reserva.dto.UsuarioDTO;

// El valor "UserAuth" es el spring.application.name del otro microservicio.
@FeignClient(name = "USERAUTH-SERVICE") 
public interface UserAuthClient {

    // Esta firma mapea a: GET http://UserAuth/api/v1/users/{id}
    @GetMapping("/api/v1/users/{id}")
    UsuarioDTO getUsuarioDetails(@PathVariable("id") Long id);
}