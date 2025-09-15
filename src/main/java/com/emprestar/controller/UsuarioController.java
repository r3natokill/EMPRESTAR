
package com.emprestar.controller;

import com.emprestar.model.Usuario;
import com.emprestar.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    // Listar apenas usuários liberados para chat
    @GetMapping("/liberados")
    public ResponseEntity<List<Usuario>> listarLiberados() {
        return ResponseEntity.ok(usuarioService.listarLiberados());
    }
    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/cadastro")
    public ResponseEntity<Usuario> cadastrar(@RequestBody Usuario usuario) {
        Usuario novoUsuario = usuarioService.cadastrarUsuario(usuario);
        return ResponseEntity.ok(novoUsuario);
    }


    @GetMapping("/{email}")
    public ResponseEntity<Usuario> buscarPorEmail(@PathVariable String email) {
        return usuarioService.buscarPorEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    // Listar todos os usuários
    @GetMapping
    public ResponseEntity<?> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    // Excluir usuário (Negar)
    @DeleteMapping("/{idUsuario}")
    public ResponseEntity<?> excluirUsuario(@PathVariable Long idUsuario) {
        try {
            usuarioService.excluirUsuario(idUsuario);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

        // Libera usuário (apenas admin)
        @PostMapping("/liberar/{idUsuario}")
        public ResponseEntity<?> liberarUsuario(@PathVariable Long idUsuario) {
            try {
                Usuario usuario = usuarioService.liberarUsuario(idUsuario);
                return ResponseEntity.ok(usuario);
            } catch (RuntimeException e) {
                return ResponseEntity.badRequest().body(e.getMessage());
            }
        }
}
