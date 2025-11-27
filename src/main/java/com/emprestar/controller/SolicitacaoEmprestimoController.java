package com.emprestar.controller;

import com.emprestar.model.SolicitacaoEmprestimo;
import com.emprestar.service.SolicitacaoEmprestimoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/emprestimos")
public class SolicitacaoEmprestimoController {
    @Autowired
    private SolicitacaoEmprestimoService service;

    @PostMapping("/solicitar")
    public ResponseEntity<?> solicitar(@RequestBody SolicitacaoEmprestimo solicitacao) {
        try {
            return ResponseEntity.ok(service.solicitar(solicitacao));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    // Endpoint para listar solicitações de empréstimo pendentes
    @GetMapping("/pendentes")
    public ResponseEntity<List<SolicitacaoEmprestimo>> listarPendentes() {
        return ResponseEntity.ok(service.listarPendentes());
    }

    @PostMapping("/aprovar/{id}")
    public ResponseEntity<SolicitacaoEmprestimo> aprovar(@PathVariable Long id) {
        return ResponseEntity.ok(service.aprovar(id));
    }

    @PostMapping("/recusar/{id}")
    public ResponseEntity<SolicitacaoEmprestimo> recusar(@PathVariable Long id) {
        return ResponseEntity.ok(service.recusar(id));
    }
}
