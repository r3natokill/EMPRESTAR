package com.emprestar.repository;

import com.emprestar.model.Equipamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EquipamentoRepository extends JpaRepository<Equipamento, Long> {
	@Query("select coalesce(sum(coalesce(e.quantidadeDisponivel, 0)), 0) from Equipamento e")
	long sumQuantidadeDisponivel();
}
