package com.emprestar.service;

import com.emprestar.model.Usuario;
import com.emprestar.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.List;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public Usuario cadastrarUsuario(Usuario usuario) {
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        usuario.setLimiteEmprestimoUsuario(3); // Obs8
        usuario.setStatus("naoliberado"); // Obs15
        return usuarioRepository.save(usuario);
    }


    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public List<Usuario> listarLiberados() {
        return usuarioRepository.findByStatus("liberado");
    }

    public Usuario salvar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

        // Libera usuário (apenas admin)
        public Usuario liberarUsuario(Long idUsuario) {
            Usuario usuario = usuarioRepository.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
            usuario.setStatus("liberado");
            return usuarioRepository.save(usuario);
        }

        // Excluir usuário (Negar)
        public void excluirUsuario(Long idUsuario) {
            if (!usuarioRepository.existsById(idUsuario)) {
                throw new RuntimeException("Usuário não encontrado");
            }
            usuarioRepository.deleteById(idUsuario);
        }
}
