package com.example.GestionCanchaHora.DTO;

import lombok.Data;
import java.util.List;

@Data
public class CanchaResponseDTO {

    private Long idCancha;
    private String nombre;
    private Double precioHora;
    private List<String> urlsFotos;
}