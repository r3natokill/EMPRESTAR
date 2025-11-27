package com.emprestar.controller;

import com.emprestar.model.Equipamento;
import com.emprestar.service.EquipamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/equipamentos")
public class EquipamentoController {
    @PutMapping("/{id}")
    public ResponseEntity<Equipamento> editar(@PathVariable Long id, @RequestBody Equipamento equipamento) {
    Equipamento existente = equipamentoService.buscarPorId(id);
    existente.setNomeEquipamento(equipamento.getNomeEquipamento());
    existente.setDescricao(equipamento.getDescricao());
    existente.setTipo(equipamento.getTipo());
    existente.setCategoria(equipamento.getCategoria());
    existente.setQuantidadeDisponivel(equipamento.getQuantidadeDisponivel());
    existente.setFotoUrl(equipamento.getFotoUrl());
    existente.setGaleria(equipamento.getGaleria());
    return ResponseEntity.ok(equipamentoService.salvar(existente));
    }
    @Autowired
    private EquipamentoService equipamentoService;

    @PostMapping
    public ResponseEntity<Equipamento> salvar(@RequestBody Equipamento equipamento) {
    return ResponseEntity.ok(equipamentoService.salvar(equipamento));
    }

    @GetMapping
    public ResponseEntity<List<Equipamento>> listarTodos() {
        return ResponseEntity.ok(equipamentoService.listarTodos());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> excluir(@PathVariable Long id) {
        try {
            equipamentoService.excluir(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalStateException e) {
            return ResponseEntity.status(409).body(e.getMessage());
        }
    }
}
