package com.franciscobravo.demo_dia1.Controller;

import com.franciscobravo.demo_dia1.Models.dto.request.UsuarioRequestDTO;
import com.franciscobravo.demo_dia1.Models.dto.response.UsuarioResponseDTO;
import com.franciscobravo.demo_dia1.Service.UsuarioService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Validated
@RestController
@Slf4j
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>>findAll(){
        List<UsuarioResponseDTO>usuarioslist = usuarioService.findAll();
        if (usuarioslist.isEmpty()){
            return  ResponseEntity.noContent().build();
        }
        return  ResponseEntity.ok(usuarioslist);
    }
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> findById(
            @PathVariable
            @Positive(message = "El ID debe ser mayor que cero")
            @Max(value = 9_999_999, message = "El ID no puede exceder 9,999,999")
            @Digits(integer = 7, fraction = 0, message = "El ID debe tener máximo 7 dígitos")
            Long id
    ) {
        return usuarioService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO>save (@Valid @RequestBody UsuarioRequestDTO requestDTO){
        UsuarioResponseDTO creado = usuarioService.save(requestDTO);
        URI location = URI.create("api/v1/usuarios"+ creado.getId());

        log.info("Usuario cread con id {}", creado.getId());
        return  ResponseEntity.created(location).body(creado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteById(
            @PathVariable
            @Max(value = 9_999_999, message = "El ID no puede exceder 9,999,999")
            @Digits(integer = 7, fraction = 0, message = "El ID debe tener máximo 7 dígitos")
            Long id
    ){
        usuarioService.deleteById(id);

        //devuelve 204 no content para eliminar exiotosa
        log.info("usuario con id {} eliminado",id);
        return  ResponseEntity.noContent().build();
    }

    // Dentro de UsuarioController.java

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> update(
            @PathVariable
            @Positive(message = "El ID debe ser mayor que cero")
            @Max(value = 9_999_999, message = "El ID no puede exceder 9,999,999")
            @Digits(integer = 7, fraction = 0, message = "El ID debe tener máximo 7 dígitos")
            Long id,
            @Valid @RequestBody UsuarioRequestDTO requestDTO
    ) {
        UsuarioResponseDTO updated = usuarioService.update(id, requestDTO);
        log.info("Usuario con id {} actualizado correctamente",id);
        return ResponseEntity.ok(updated); // Devuelve 200 OK con el recurso actualizado
    }
}
