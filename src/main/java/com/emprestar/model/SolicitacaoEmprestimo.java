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
    private Boolean termoAceito;
    @Column(length = 120)
    private String assinaturaTermo;
    @Column(columnDefinition = "TEXT")
    private String textoTermo;
    private LocalDateTime dataAssinatura;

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
    public Boolean getTermoAceito() { return termoAceito; }
    public void setTermoAceito(Boolean termoAceito) { this.termoAceito = termoAceito; }
    public String getAssinaturaTermo() { return assinaturaTermo; }
    public void setAssinaturaTermo(String assinaturaTermo) { this.assinaturaTermo = assinaturaTermo; }
    public String getTextoTermo() { return textoTermo; }
    public void setTextoTermo(String textoTermo) { this.textoTermo = textoTermo; }
    public LocalDateTime getDataAssinatura() { return dataAssinatura; }
    public void setDataAssinatura(LocalDateTime dataAssinatura) { this.dataAssinatura = dataAssinatura; }
}
