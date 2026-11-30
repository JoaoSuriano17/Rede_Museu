package br.edu.ifsp.scl.rede_museu.model.domain;

import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Curador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private int salario;

    private String formacao;
    
    @OneToMany(mappedBy = "curador")
    @JsonIgnore
    private List<Exposicao> exposicoes = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long v) {
        id = v;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String v) {
        nome = v;
    }

    public int getSalario() {
        return salario;
    }

    public void setSalario(int v) {
        salario = v;
    }

    public String getFormacao() {
        return formacao;
    }

    public void setFormacao(String v) {
        formacao = v;
    }

    public List<Exposicao> getExposicoes() {
        return exposicoes;
    }

    public void setExposicoes(List<Exposicao> v) {
        exposicoes = v;
    }
}
