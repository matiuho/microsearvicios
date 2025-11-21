package com.example.Reserva.dto;

import lombok.Data;
import java.util.List;

@Data
public class CanchaDTO {
    
    private Long idCancha;
    private String nombre;
    private Double precioHora;
    private List<String> urlsFotos;
}