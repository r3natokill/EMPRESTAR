package com.emprestar.controller;

import com.emprestar.model.SuporteChat;
import com.emprestar.service.SuporteChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/suporte-chat")
public class SuporteChatController {
    @Autowired
    private SuporteChatService suporteChatService;

    @PostMapping
    public ResponseEntity<SuporteChat> salvar(@RequestBody SuporteChat chat) {
        return ResponseEntity.ok(suporteChatService.salvar(chat));
    }

    @GetMapping
    public ResponseEntity<List<SuporteChat>> listarTodos() {
        return ResponseEntity.ok(suporteChatService.listarTodos());
    }
}
