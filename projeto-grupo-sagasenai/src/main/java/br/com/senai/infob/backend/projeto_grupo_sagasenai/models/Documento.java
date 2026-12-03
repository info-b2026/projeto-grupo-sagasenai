package br.com.senai.infob.backend.projeto_grupo_sagasenai.models;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table (name = "documento")
public class Documento {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private Integer id;

    @Column (name = "nome")
    private String nome;

    @Column (name = "dataUpload")
    private LocalDateTime dataUpload;

    @ManyToMany 
    @JoinTable(
        name = "documento_chamado",
        joinColumns = @JoinColumn (name="documento_id", referencedColumnName = "id"),
        inverseJoinColumns = @JoinColumn (name="chamado_id", referencedColumnName = "id")
    )
    private List<Chamado> chamado;

    public Documento() {
    }

    public Documento(Integer id, String nome, LocalDateTime dataUpload, List<Chamado> chamado) {
        this.id = id;
        this.nome = nome;
        this.dataUpload = dataUpload;
        this.chamado = chamado;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDateTime getDataUpload() {
        return dataUpload;
    }

    public void setDataUpload(LocalDateTime dataUpload) {
        this.dataUpload = dataUpload;
    }

    public List<Chamado> getChamado() {
        return chamado;
    }

    public void setChamado(List<Chamado> chamado) {
        this.chamado = chamado;
    }

    

    
}
