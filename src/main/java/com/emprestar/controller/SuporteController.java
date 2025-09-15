package com.emprestar.controller;

import com.emprestar.model.Suporte;
import com.emprestar.service.SuporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/suportes")
public class SuporteController {
    // Endpoint para listar todos os suportes/admins
    @GetMapping
    public ResponseEntity<?> listarTodos() {
        return ResponseEntity.ok(suporteService.listarTodos());
    }
    @Autowired
    private SuporteService suporteService;

    @PostMapping("/cadastro")
    public ResponseEntity<Suporte> cadastrar(@RequestBody Suporte suporte) {
        Suporte novoSuporte = suporteService.cadastrarSuporte(suporte);
        return ResponseEntity.ok(novoSuporte);
    }

        // Cadastro de suporte atendente (apenas admin)
        @PostMapping("/cadastro-atendente")
        public ResponseEntity<?> cadastrarAtendente(@RequestBody Suporte suporte, @RequestParam String usuarioAdmin) {
            // Verifica se o usuário é admin
            var adminOpt = suporteService.buscarPorUsuario(usuarioAdmin);
            if (adminOpt.isEmpty() || !"admin".equals(adminOpt.get().getNivelDeAcesso())) {
                return ResponseEntity.status(403).body("Apenas admin pode cadastrar atendente.");
            }
            suporte.setNivelDeAcesso("atendente");
            Suporte novoAtendente = suporteService.cadastrarSuporte(suporte);
            return ResponseEntity.ok(novoAtendente);
        }

    @GetMapping("/{usuario}")
    public ResponseEntity<Suporte> buscarPorUsuario(@PathVariable String usuario) {
        return suporteService.buscarPorUsuario(usuario)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

        // Dashboard do admin
        @GetMapping("/dashboard")
        public ResponseEntity<?> dashboard() {
            return ResponseEntity.ok(suporteService.dashboardAdmin());
        }
}
