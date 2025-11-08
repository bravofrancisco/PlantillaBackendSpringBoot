package com.franciscobravo.demo_dia1.Repository;

import com.franciscobravo.demo_dia1.Models.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long > {
    // Este método lo genera Spring automáticamente
    boolean existsByEmail(String email);
}
