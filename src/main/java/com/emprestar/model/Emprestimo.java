package com.emprestar.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Emprestimo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEmprestimo;

    @ManyToOne
    @JoinColumn(name = "idUsuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "idEquipamento")
    private Equipamento equipamento;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime dataEmprestimo;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime dataDevolucao;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime dataPrevistaDevolucao;
    private String status; // ativo, devolvido, atrasado
    @Column(length = 120)
    private String assinaturaTermo;
    @Column(columnDefinition = "TEXT")
    private String textoTermo;
    private LocalDateTime dataAssinaturaTermo;
    
    public Long getIdEmprestimo() { return idEmprestimo; }
    public void setIdEmprestimo(Long idEmprestimo) { this.idEmprestimo = idEmprestimo; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public Equipamento getEquipamento() { return equipamento; }
    public void setEquipamento(Equipamento equipamento) { this.equipamento = equipamento; }
    public LocalDateTime getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDateTime dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }
    public LocalDateTime getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(LocalDateTime dataDevolucao) { this.dataDevolucao = dataDevolucao; }
    public LocalDateTime getDataPrevistaDevolucao() { return dataPrevistaDevolucao; }
    public void setDataPrevistaDevolucao(LocalDateTime dataPrevistaDevolucao) { this.dataPrevistaDevolucao = dataPrevistaDevolucao; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAssinaturaTermo() { return assinaturaTermo; }
    public void setAssinaturaTermo(String assinaturaTermo) { this.assinaturaTermo = assinaturaTermo; }
    public String getTextoTermo() { return textoTermo; }
    public void setTextoTermo(String textoTermo) { this.textoTermo = textoTermo; }
    public LocalDateTime getDataAssinaturaTermo() { return dataAssinaturaTermo; }
    public void setDataAssinaturaTermo(LocalDateTime dataAssinaturaTermo) { this.dataAssinaturaTermo = dataAssinaturaTermo; }
}
