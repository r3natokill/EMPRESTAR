package com.emprestar.service;

import com.emprestar.model.Equipamento;
import com.emprestar.repository.EquipamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EquipamentoService {
    public Equipamento buscarPorId(Long id) {
        return equipamentoRepository.findById(id).orElseThrow(() -> new RuntimeException("Equipamento não encontrado"));
    }
    @Autowired
    private EquipamentoRepository equipamentoRepository;

    public Equipamento salvar(Equipamento equipamento) {
        return equipamentoRepository.save(equipamento);
    }

    public List<Equipamento> listarTodos() {
        return equipamentoRepository.findAll();
    }

    public void excluir(Long id) {
        equipamentoRepository.deleteById(id);
    }
}
