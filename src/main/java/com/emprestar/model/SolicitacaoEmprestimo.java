package com.emprestar.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class SolicitacaoEmprestimo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long idEquipamento;
    private Long idUsuario;
    private String motivo;
    private String observacoes;
    private LocalDateTime dataSolicitacao;
    private String dataDesejada;
    private String status; // pendente, aprovado, recusado

    // Getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getIdEquipamento() { return idEquipamento; }
    public void setIdEquipamento(Long idEquipamento) { this.idEquipamento = idEquipamento; }
    public Long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    public LocalDateTime getDataSolicitacao() { return dataSolicitacao; }
    public void setDataSolicitacao(LocalDateTime dataSolicitacao) { this.dataSolicitacao = dataSolicitacao; }
    public String getDataDesejada() { return dataDesejada; }
    public void setDataDesejada(String dataDesejada) { this.dataDesejada = dataDesejada; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
