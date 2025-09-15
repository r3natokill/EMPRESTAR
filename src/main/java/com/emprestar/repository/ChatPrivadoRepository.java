package com.emprestar.repository;

import com.emprestar.model.ChatPrivado;
import com.emprestar.model.Usuario;
import com.emprestar.model.Suporte;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface ChatPrivadoRepository extends JpaRepository<ChatPrivado, Long> {
    Optional<ChatPrivado> findByUsuarioAndSuporte(Usuario usuario, Suporte suporte);
    List<ChatPrivado> findBySuporte(Suporte suporte);
    List<ChatPrivado> findByUsuario(Usuario usuario);
}
