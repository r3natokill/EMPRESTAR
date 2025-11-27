package com.emprestar.service;

import com.emprestar.model.Emprestimo;
import com.emprestar.model.Equipamento;
import com.emprestar.repository.EmprestimoRepository;
import com.emprestar.repository.EquipamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class EquipamentoService {
    public Equipamento buscarPorId(Long id) {
        return equipamentoRepository.findById(id).orElseThrow(() -> new RuntimeException("Equipamento não encontrado"));
    }

    @Autowired
    private EquipamentoRepository equipamentoRepository;

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    public Equipamento salvar(Equipamento equipamento) {
        return equipamentoRepository.save(equipamento);
    }

    public List<Equipamento> listarTodos() {
        return equipamentoRepository.findAll();
    }

    public void excluir(Long id) {
    List<String> statusBloqueados = List.of("ativo", "atrasado");
        long emprestimosVinculados = emprestimoRepository.countByEquipamento_IdEquipamentoAndStatusIn(id, statusBloqueados);
        if (emprestimosVinculados > 0) {
            throw new IllegalStateException("Não é possível excluir o equipamento, pois há " + emprestimosVinculados + " empréstimo(s) ativo(s) ou atrasado(s) vinculado(s). Finalize-os antes de tentar novamente.");
        }
        List<Emprestimo> historico = emprestimoRepository.findByEquipamento_IdEquipamento(id);
        if (!historico.isEmpty()) {
            List<Emprestimo> emprestimosParaRemover = new ArrayList<>();
            for (Emprestimo emprestimo : historico) {
                String status = emprestimo.getStatus();
                if (status == null || !statusBloqueados.contains(status)) {
                    emprestimosParaRemover.add(emprestimo);
                }
            }
            if (!emprestimosParaRemover.isEmpty()) {
                // Remove históricos devolvidos antes da exclusão do equipamento
                emprestimoRepository.deleteAll(emprestimosParaRemover);
            }
        }
        try {
            equipamentoRepository.deleteById(id);
        } catch (DataIntegrityViolationException ex) {
            throw new IllegalStateException("Não é possível excluir o equipamento, pois existem registros de empréstimo no histórico. Considere excluir ou arquivar esses registros antes de tentar novamente.");
        }
    }
}
