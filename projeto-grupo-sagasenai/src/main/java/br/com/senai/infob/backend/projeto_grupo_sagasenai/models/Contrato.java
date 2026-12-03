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
@Table (name="contrato")
public class Contrato {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private Integer id;

    @Column (name = "nome")
    private String nome;

    @Column (name = "código")
    private String código;

    @Column (name = "data")
    private LocalDate data;

    @Column (name = "processo")
    private String processo;

    @Column (name = "area")
    private String area;

    @ManyToOne
    @JoinColumn(name="usuario_id")
    private Usuario usuario;

    public Contrato() {
    }

    public Contrato(Integer id, String nome, String código, LocalDate data, String processo, String area,
            Usuario usuario) {
        this.id = id;
        this.nome = nome;
        this.código = código;
        this.data = data;
        this.processo = processo;
        this.area = area;
        this.usuario = usuario;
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

    public String getCódigo() {
        return código;
    }

    public void setCódigo(String código) {
        this.código = código;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getProcesso() {
        return processo;
    }

    public void setProcesso(String processo) {
        this.processo = processo;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    } 

    


}
