package com.emprestar.controller;

import com.emprestar.model.Usuario;
import com.emprestar.model.Suporte;
import com.emprestar.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/login-usuario")
    public ResponseEntity<?> loginUsuario(@RequestBody Map<String, String> login) {
        String email = login.get("email");
        String senha = login.get("senha");
        try {
            return authService.autenticarUsuario(email, senha)
                .map(usuario -> ResponseEntity.ok((Object) usuario))
                .orElse(ResponseEntity.status(401).body("Credenciais inválidas."));
        } catch (RuntimeException e) {
            return ResponseEntity.status(403).body(e.getMessage());
        }
    }

    @PostMapping("/login-suporte")
    public ResponseEntity<?> loginSuporte(@RequestBody Map<String, String> login) {
        String usuario = login.get("usuario");
        String senha = login.get("senha");
        return authService.autenticarSuporte(usuario, senha)
            .map(suporte -> ResponseEntity.ok((Object) suporte))
            .orElse(ResponseEntity.status(401).body("Credenciais inválidas."));
    }
}
