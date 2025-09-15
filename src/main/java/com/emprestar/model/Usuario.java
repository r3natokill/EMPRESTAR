package com.emprestar.model;

import jakarta.persistence.*;
@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuario;
    private String nome;
    @Column(unique = true)
    private String email;
    private String senha;
    private Integer limiteEmprestimoUsuario;
    private String status; // liberado ou naoliberado

    public Long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public Integer getLimiteEmprestimoUsuario() { return limiteEmprestimoUsuario; }
    public void setLimiteEmprestimoUsuario(Integer limiteEmprestimoUsuario) { this.limiteEmprestimoUsuario = limiteEmprestimoUsuario; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
