package br.com.senai.infob.backend.projeto_grupo_sagasenai.models;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name = "pendencia")
public class Pendencia {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private Integer id;

    @Column (name = "descricao")
    private String descricao;

    @Column (name = "dataAbertura")
    private LocalDate dataAbertura;

    @Column (name = "dataResolucao")
    private LocalDate dataResolucao;

    @Column (name = "status")
    private String status;

    @ManyToOne
    @JoinColumn (name = "chamado_id")
    private Chamado chamado;

    public Pendencia() {
    }

    public Pendencia(Integer id, String descricao, LocalDate dataAbertura, LocalDate dataResolucao, String status,
            Chamado chamado) {
        this.id = id;
        this.descricao = descricao;
        this.dataAbertura = dataAbertura;
        this.dataResolucao = dataResolucao;
        this.status = status;
        this.chamado = chamado;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public LocalDate getDataResolucao() {
        return dataResolucao;
    }

    public void setDataResolucao(LocalDate dataResolucao) {
        this.dataResolucao = dataResolucao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Chamado getChamado() {
        return chamado;
    }

    public void setChamado(Chamado chamado) {
        this.chamado = chamado;
    }

    
}
