package com.emprestar.repository;

import com.emprestar.model.Suporte;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SuporteRepository extends JpaRepository<Suporte, Long> {
    Optional<Suporte> findByUsuario(String usuario);
}
