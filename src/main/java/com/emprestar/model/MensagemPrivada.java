package com.emprestar.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class MensagemPrivada {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "chat_privado_id")
    @com.fasterxml.jackson.annotation.JsonBackReference
    private ChatPrivado chatPrivado;

    private String remetente; // "usuario" ou "suporte"
    private String identificacao;
    private String conteudo;
    private LocalDateTime dataHora;

    // Getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ChatPrivado getChatPrivado() { return chatPrivado; }
    public void setChatPrivado(ChatPrivado chatPrivado) { this.chatPrivado = chatPrivado; }
    public String getRemetente() { return remetente; }
    public void setRemetente(String remetente) { this.remetente = remetente; }
    @com.fasterxml.jackson.annotation.JsonProperty("identificacao")
    public String getIdentificacao() { return identificacao; }
    public void setIdentificacao(String identificacao) { this.identificacao = identificacao; }
    public String getConteudo() { return conteudo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
}
