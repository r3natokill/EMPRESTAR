
package com.emprestar.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Equipamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEquipamento;
    private String nomeEquipamento;
    private String descricao;
    @Column(length = 100)
    private String tipo;
    @Column(length = 100)
    private String categoria;
    private Integer quantidadeDisponivel;
    @Column(columnDefinition = "TEXT")
    private String fotoUrl; // URL ou base64 da foto principal

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "equipamento_galeria", joinColumns = @JoinColumn(name = "equipamento_id"))
    @Column(name = "imagem", columnDefinition = "TEXT")
    private List<String> galeria; // lista de imagens extras (base64 ou url)

    public Long getIdEquipamento() { return idEquipamento; }
    public void setIdEquipamento(Long idEquipamento) { this.idEquipamento = idEquipamento; }
    public String getNomeEquipamento() { return nomeEquipamento; }
    public void setNomeEquipamento(String nomeEquipamento) { this.nomeEquipamento = nomeEquipamento; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public Integer getQuantidadeDisponivel() { return quantidadeDisponivel; }
    public void setQuantidadeDisponivel(Integer quantidadeDisponivel) { this.quantidadeDisponivel = quantidadeDisponivel; }
    public String getFotoUrl() { return fotoUrl; }
    public void setFotoUrl(String fotoUrl) { this.fotoUrl = fotoUrl; }
    public List<String> getGaleria() { return galeria; }
    public void setGaleria(List<String> galeria) { this.galeria = galeria; }
}
