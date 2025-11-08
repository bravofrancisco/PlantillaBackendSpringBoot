package com.franciscobravo.demo_dia1.Service;

import com.franciscobravo.demo_dia1.Models.dto.request.UsuarioRequestDTO;
import com.franciscobravo.demo_dia1.Models.dto.response.UsuarioResponseDTO;
import com.franciscobravo.demo_dia1.Models.entity.UsuarioEntity;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    List<UsuarioResponseDTO>findAll();
    Optional<UsuarioResponseDTO>findById(Long id);
    UsuarioResponseDTO save (UsuarioRequestDTO requestDTO);
    void deleteById(Long id);
    UsuarioResponseDTO update (Long id, UsuarioRequestDTO requestDTO);
}
