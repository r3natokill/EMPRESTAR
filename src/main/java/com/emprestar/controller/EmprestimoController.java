package com.emprestar.controller;

import com.emprestar.model.Emprestimo;
import com.emprestar.service.EmprestimoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/emprestimos")
public class EmprestimoController {
    @Autowired
    private EmprestimoService emprestimoService;


    // Realizar empréstimo
    @PostMapping("/realizar")
    public ResponseEntity<?> realizarEmprestimo(@RequestBody EmprestimoRequest request) {
        try {
            Emprestimo emp = emprestimoService.realizarEmprestimo(request.idUsuario, request.idEquipamento);
            return ResponseEntity.ok(emp);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Devolver empréstimo (compatível com frontend)
    @PostMapping("/{idEmprestimo}/devolver")
    public ResponseEntity<?> devolverEmprestimo(@PathVariable Long idEmprestimo) {
        try {
            Emprestimo emp = emprestimoService.devolverEmprestimo(idEmprestimo);
            return ResponseEntity.ok(emp);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Atualizar status atrasado
    @PostMapping("/atualizar-atrasados")
    public ResponseEntity<?> atualizarAtrasados() {
        emprestimoService.atualizarStatusAtrasados();
        return ResponseEntity.ok("Status de empréstimos atrasados atualizado.");
    }

    @GetMapping
    public ResponseEntity<List<Emprestimo>> listarTodos() {
        return ResponseEntity.ok(emprestimoService.listarTodos());
    }

        // Relatório: quantidade de empréstimos por usuário
        @GetMapping("/relatorio-por-usuario")
        public ResponseEntity<?> relatorioPorUsuario() {
            return ResponseEntity.ok(emprestimoService.relatorioEmprestimosPorUsuario());
        }

        // Filtro: empréstimos por usuário
        @GetMapping("/usuario/{idUsuario}")
        public ResponseEntity<List<Emprestimo>> listarPorUsuario(@PathVariable Long idUsuario) {
            return ResponseEntity.ok(emprestimoService.listarPorUsuario(idUsuario));
        }

    // DTO para requisição de empréstimo
    public static class EmprestimoRequest {
        public Long idUsuario;
        public Long idEquipamento;
    }
}
