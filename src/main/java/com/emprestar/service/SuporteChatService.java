package com.emprestar.service;

import com.emprestar.model.SuporteChat;
import com.emprestar.repository.SuporteChatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SuporteChatService {
    @Autowired
    private SuporteChatRepository suporteChatRepository;

    public SuporteChat salvar(SuporteChat chat) {
        return suporteChatRepository.save(chat);
    }

    public List<SuporteChat> listarTodos() {
        return suporteChatRepository.findAll();
    }
}
