package com.emprestar.repository;

import com.emprestar.model.MensagemPrivada;
import com.emprestar.model.ChatPrivado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MensagemPrivadaRepository extends JpaRepository<MensagemPrivada, Long> {
    List<MensagemPrivada> findByChatPrivadoOrderByDataHoraAsc(ChatPrivado chatPrivado);
}
