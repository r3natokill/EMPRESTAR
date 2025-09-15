package com.emprestar.service;

import com.emprestar.model.ChatPrivado;
import com.emprestar.model.MensagemPrivada;
import com.emprestar.model.Usuario;
import com.emprestar.model.Suporte;
import com.emprestar.repository.ChatPrivadoRepository;
import com.emprestar.repository.MensagemPrivadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ChatPrivadoService {
    @Autowired
    private ChatPrivadoRepository chatPrivadoRepository;
    @Autowired
    private MensagemPrivadaRepository mensagemPrivadaRepository;

    public ChatPrivado getOrCreateChat(Usuario usuario, Suporte suporte) {
        Optional<ChatPrivado> chatOpt = chatPrivadoRepository.findByUsuarioAndSuporte(usuario, suporte);
        if (chatOpt.isPresent()) {
            return chatOpt.get();
        } else {
            ChatPrivado chat = new ChatPrivado();
            chat.setUsuario(usuario);
            chat.setSuporte(suporte);
            return chatPrivadoRepository.save(chat);
        }
    }

    public List<MensagemPrivada> getMensagens(ChatPrivado chatPrivado) {
        return mensagemPrivadaRepository.findByChatPrivadoOrderByDataHoraAsc(chatPrivado);
    }

    public MensagemPrivada enviarMensagem(ChatPrivado chatPrivado, String remetente, String identificacao, String conteudo) {
        MensagemPrivada msg = new MensagemPrivada();
        msg.setChatPrivado(chatPrivado);
        msg.setRemetente(remetente);
        msg.setIdentificacao(identificacao);
        msg.setConteudo(conteudo);
        msg.setDataHora(java.time.LocalDateTime.now());
        return mensagemPrivadaRepository.save(msg);
    }
}
