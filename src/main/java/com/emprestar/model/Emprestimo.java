package com.emprestar.model;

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

    private LocalDateTime dataEmprestimo;
    private LocalDateTime dataDevolucao;
    private String status; // ativo, devolvido, atrasado
    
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
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }
