package com.franciscobravo.demo_dia1.Service;

import com.franciscobravo.demo_dia1.Models.dto.request.UsuarioRequestDTO;
import com.franciscobravo.demo_dia1.Models.dto.response.UsuarioResponseDTO;
import com.franciscobravo.demo_dia1.Models.entity.UsuarioEntity;
import com.franciscobravo.demo_dia1.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements  UsuarioService{


    private final UsuarioRepository usuarioRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }


    @Override
    public List<UsuarioResponseDTO> findAll() {
        //aqui devolvemos los datos necesarios
        return usuarioRepository.findAll().stream()
                .map(entity -> new UsuarioResponseDTO(
                        entity.getId(),
                        entity.getUsername(),
                        entity.getEmail()
                )).toList();
    }

    @Override
    public Optional<UsuarioResponseDTO> findById(Long id) {
        return usuarioRepository.findById(id)
                .map(entity->new UsuarioResponseDTO(
                        entity.getId(),
                        entity.getUsername(),
                        entity.getEmail()
                ));
    }

    @Override
    public UsuarioResponseDTO save(UsuarioRequestDTO requestDTO) {

        if (usuarioRepository.existsByEmail(requestDTO.getEmail())) {
            throw  new IllegalArgumentException("el email esta en uso");
        }

        UsuarioEntity entity = new UsuarioEntity();
        entity.setUsername(requestDTO.getUsername());
        entity.setEmail(requestDTO.getEmail());
        entity.setPassword(requestDTO.getPassword());
        UsuarioEntity saved = usuarioRepository.save(entity);

        return  new UsuarioResponseDTO(
                saved.getId(),
                saved.getUsername(),
                saved.getEmail()
        );
    }

    @Override
    public void deleteById(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw  new IllegalArgumentException("El usuario con id" + id + "no encontrado");
        }
        //2. si existe, eliminarlo
        usuarioRepository.deleteById(id);
    }

    @Override
    public UsuarioResponseDTO update(Long id, UsuarioRequestDTO requestDTO) {
        // 1. Verificar si el usuario a actualizar existe (para 404 Not Found)
        UsuarioEntity existe = usuarioRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("usuario con id"+ id + "no encontrado"));

        // 2. Validar unicidad del email
        // Solo verificar si el email se cambió y si el nuevo email ya está en uso por otro usuario
        if (!existe.getEmail().equals(requestDTO.getEmail()) && usuarioRepository.existsByEmail(requestDTO.getEmail())){
            throw new IllegalArgumentException("El nuevo email ya está en uso.");
        }
        // 3. Actualizar campos
        existe.setUsername(requestDTO.getUsername());
        existe.setEmail(requestDTO.getEmail());

        // 4. Manejo de la contraseña (CRÍTICO DE SEGURIDAD)
        // Se asume que el DTO de REQUEST siempre envía la contraseña para PUT.
        // Si la contraseña existe, debe ser hasheada antes de guardarse.

        existe.setPassword(requestDTO.getPassword());

        // 5. Guardar la entidad actualizada
        UsuarioEntity updateEntity = usuarioRepository.save(existe);


        //6.- mapear y devolver el dto de respuesta
        return  new UsuarioResponseDTO(
                updateEntity.getId(),
                updateEntity.getUsername(),
                updateEntity.getEmail()
        );
    }
}
