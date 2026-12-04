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
@Table (name = "historico")
public class Historico {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private Integer id;

    @Column (name = "data")
    private LocalDate data;

    @Column (name = "statusAntigo")
    private String statusAntigo;

    @Column (name = "statusNovo")
    private String statusNovo;

    @Column (name = "observacao")
    private String observacao;

    @ManyToOne 
    @JoinColumn(name = "chamado_id")
    private Chamado chamado;

    public Historico() {
    }

    public Historico(Chamado chamado, LocalDate data, Integer id, String observacao, String statusAntigo, String statusNovo) {
        this.chamado = chamado;
        this.data = data;
        this.id = id;
        this.observacao = observacao;
        this.statusAntigo = statusAntigo;
        this.statusNovo = statusNovo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getStatusAntigo() {
        return statusAntigo;
    }

    public void setStatusAntigo(String statusAntigo) {
        this.statusAntigo = statusAntigo;
    }

    public String getStatusNovo() {
        return statusNovo;
    }

    public void setStatusNovo(String statusNovo) {
        this.statusNovo = statusNovo;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Chamado getChamado() {
        return chamado;
    }

    public void setChamado(Chamado chamado) {
        this.chamado = chamado;
    }


}
