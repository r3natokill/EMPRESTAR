package com.emprestar.controller;

import com.emprestar.model.ChatPrivado;
import com.emprestar.model.MensagemPrivada;
import com.emprestar.model.Usuario;
import com.emprestar.model.Suporte;
import com.emprestar.service.ChatPrivadoService;
import com.emprestar.repository.ChatPrivadoRepository;
import com.emprestar.repository.MensagemPrivadaRepository;
import com.emprestar.repository.UsuarioRepository;
import com.emprestar.repository.SuporteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat-privado")
public class ChatPrivadoController {
    @Autowired
    private ChatPrivadoService chatPrivadoService;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private SuporteRepository suporteRepository;

    // Buscar mensagens do chat privado entre usuário e suporte
    @GetMapping("/{idUsuario}/{idSuporte}")
    public List<MensagemPrivada> getMensagens(@PathVariable Long idUsuario, @PathVariable(required = false) Long idSuporte) {
        Usuario usuario = usuarioRepository.findById(idUsuario).orElse(null);
        Suporte suporte = null;
        if (idSuporte != null) {
            suporte = suporteRepository.findById(idSuporte).orElse(null);
        }
        if (suporte == null) {
            // Busca o admin padrão
            java.util.Optional<Suporte> adminOpt = suporteRepository.findAll().stream()
                .filter(s -> "admin".equalsIgnoreCase(s.getNivelDeAcesso()))
                .findFirst();
            suporte = adminOpt.orElse(null);
        }
        if (usuario == null || suporte == null) {
            throw new org.springframework.web.server.ResponseStatusException(
                org.springframework.http.HttpStatus.NOT_FOUND,
                (usuario == null ? "Usuário não encontrado. " : "") + (suporte == null ? "Suporte admin não encontrado." : "")
            );
        }
        ChatPrivado chat = chatPrivadoService.getOrCreateChat(usuario, suporte);
        return chatPrivadoService.getMensagens(chat);
    }

    // Enviar mensagem no chat privado
    @PostMapping("/{idUsuario}/{idSuporte}")
    public MensagemPrivada enviarMensagem(@PathVariable Long idUsuario, @PathVariable(required = false) Long idSuporte, @RequestBody MensagemPrivada msg) {
        Usuario usuario = usuarioRepository.findById(idUsuario).orElse(null);
        Suporte suporte = null;
        if (idSuporte != null) {
            suporte = suporteRepository.findById(idSuporte).orElse(null);
        }
        if (suporte == null) {
            // Busca o admin padrão
            java.util.Optional<Suporte> adminOpt = suporteRepository.findAll().stream()
                .filter(s -> "admin".equalsIgnoreCase(s.getNivelDeAcesso()))
                .findFirst();
            suporte = adminOpt.orElse(null);
        }
        if (usuario == null || suporte == null) {
            throw new org.springframework.web.server.ResponseStatusException(
                org.springframework.http.HttpStatus.NOT_FOUND,
                (usuario == null ? "Usuário não encontrado. " : "") + (suporte == null ? "Suporte admin não encontrado." : "")
            );
        }
        ChatPrivado chat = chatPrivadoService.getOrCreateChat(usuario, suporte);
        return chatPrivadoService.enviarMensagem(chat, msg.getRemetente(), msg.getIdentificacao(), msg.getConteudo());
    }
}
