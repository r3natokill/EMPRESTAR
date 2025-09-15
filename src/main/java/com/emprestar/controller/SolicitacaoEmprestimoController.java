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
    public ResponseEntity<SolicitacaoEmprestimo> solicitar(@RequestBody SolicitacaoEmprestimo solicitacao) {
        return ResponseEntity.ok(service.solicitar(solicitacao));
    }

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
