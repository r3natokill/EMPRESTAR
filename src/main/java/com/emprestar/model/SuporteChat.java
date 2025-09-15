package com.emprestar.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class SuporteChat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "idSuporte")
    private Suporte suporte;

    @ManyToOne
    @JoinColumn(name = "idUsuario")
    private Usuario usuario;

    private String mensagem;
    private String identificacao;
    private LocalDateTime dataEnvio;
    private String status;
    
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public Suporte getSuporte() { return suporte; }
        public void setSuporte(Suporte suporte) { this.suporte = suporte; }
        public Usuario getUsuario() { return usuario; }
        public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
    public String getIdentificacao() { return identificacao; }
    public void setIdentificacao(String identificacao) { this.identificacao = identificacao; }
        public LocalDateTime getDataEnvio() { return dataEnvio; }
        public void setDataEnvio(LocalDateTime dataEnvio) { this.dataEnvio = dataEnvio; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }
