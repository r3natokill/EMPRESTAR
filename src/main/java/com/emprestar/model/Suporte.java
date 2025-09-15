package com.emprestar.model;

import jakarta.persistence.*;
@Entity
public class Suporte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSuporte;
    private String nome;
    private String senha;
    private String usuario;
    private String nivelDeAcesso; // admin ou atendente

    public Long getIdSuporte() { return idSuporte; }
    public void setIdSuporte(Long idSuporte) { this.idSuporte = idSuporte; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getNivelDeAcesso() { return nivelDeAcesso; }
    public void setNivelDeAcesso(String nivelDeAcesso) { this.nivelDeAcesso = nivelDeAcesso; }
}
