package com.emprestar.service;

import com.emprestar.model.Usuario;
import com.emprestar.model.Suporte;
import com.emprestar.repository.UsuarioRepository;
import com.emprestar.repository.SuporteRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final SuporteRepository suporteRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsuarioRepository usuarioRepository,
                       SuporteRepository suporteRepository,
                       PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.suporteRepository = suporteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<Usuario> autenticarUsuario(String email, String senha) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);
        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            if (!usuario.getStatus().equals("liberado")) {
                throw new RuntimeException("Usuário não liberado. Aguarde aprovação do suporte.");
            }
            if (passwordEncoder.matches(senha, usuario.getSenha())) {
                return Optional.of(usuario);
            }
        }
        return Optional.empty();
    }

    public Optional<Suporte> autenticarSuporte(String usuario, String senha) {
        Optional<Suporte> suporteOpt = suporteRepository.findByUsuario(usuario);
        if (suporteOpt.isPresent()) {
            Suporte suporte = suporteOpt.get();
            if (passwordEncoder.matches(senha, suporte.getSenha())) {
                return Optional.of(suporte);
            }
        }
        return Optional.empty();
    }
}
