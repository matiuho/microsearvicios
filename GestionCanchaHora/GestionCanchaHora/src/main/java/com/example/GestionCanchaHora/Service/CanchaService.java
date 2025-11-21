package com.example.GestionCanchaHora.Service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.GestionCanchaHora.DTO.CanchaResponseDTO;
import com.example.GestionCanchaHora.Model.Cancha;
import com.example.GestionCanchaHora.Repository.CanchaRepository;

import org.springframework.beans.BeanUtils;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CanchaService {

    private final CanchaRepository canchaRepository;

    public CanchaService(CanchaRepository canchaRepository) {
        this.canchaRepository = canchaRepository;
    }

    // --- Conversión de Entidad a DTO ---
    private CanchaResponseDTO convertToDto(Cancha cancha) {
        CanchaResponseDTO dto = new CanchaResponseDTO();
        BeanUtils.copyProperties(cancha, dto);
        
        // Mapeo específico de la lista de Fotos a una lista de Strings (URLs)
        List<String> urls = cancha.getFotos().stream()
                                  .map(foto -> foto.getFoto()) // 'foto' es la URL/ruta en la entidad Foto
                                  .collect(Collectors.toList());
        dto.setUrlsFotos(urls);
        return dto;
    }

    // --- Métodos de CRUD y Consulta ---

    @Transactional(readOnly = true)
    public List<CanchaResponseDTO> findAllCanchas() {
        return canchaRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // Método crucial para la comunicación entre microservicios
    @Transactional(readOnly = true)
    public Optional<CanchaResponseDTO> findCanchaById(Long id) {
        return canchaRepository.findById(id)
                .map(this::convertToDto);
    }
    
    @Transactional
    public Cancha saveCancha(Cancha cancha) {
        // Lógica de negocio antes de guardar
        return canchaRepository.save(cancha);
    }
    
    // ... otros métodos (actualizar, eliminar)
}