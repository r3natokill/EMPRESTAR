package com.emprestar.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class ChatPrivado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "suporte_id")
    private Suporte suporte;

    @OneToMany(mappedBy = "chatPrivado", cascade = CascadeType.ALL)
    @com.fasterxml.jackson.annotation.JsonManagedReference
    private List<MensagemPrivada> mensagens;

    // Getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public Suporte getSuporte() { return suporte; }
    public void setSuporte(Suporte suporte) { this.suporte = suporte; }
    public List<MensagemPrivada> getMensagens() { return mensagens; }
    public void setMensagens(List<MensagemPrivada> mensagens) { this.mensagens = mensagens; }
}
