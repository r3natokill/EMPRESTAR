package com.emprestar.repository;

import com.emprestar.model.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
	List<Emprestimo> findByStatus(String status);

	long countByStatus(String status);

	long countByEquipamento_IdEquipamento(Long idEquipamento);

	long countByEquipamento_IdEquipamentoAndStatusIn(Long idEquipamento, java.util.Collection<String> status);

	List<Emprestimo> findByEquipamento_IdEquipamento(Long idEquipamento);
}
