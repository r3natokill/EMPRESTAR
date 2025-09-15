package com.emprestar.repository;

import com.emprestar.model.SolicitacaoEmprestimo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SolicitacaoEmprestimoRepository extends JpaRepository<SolicitacaoEmprestimo, Long> {
    List<SolicitacaoEmprestimo> findByStatus(String status);
}
