package br.edu.ifsp.scl.rede_museu.model.domain;

import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Museu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 175, nullable = false)
    private String nome;

    @Column(nullable = false)
    private String logradouro;

    @Column(nullable = false)
    private int numero;

    @Column(length = 8, nullable = false)
    private String cep;

    @Column(columnDefinition = "TEXT")
    private String descricao;
    
    @OneToMany(mappedBy = "museu")
    @JsonIgnore
    private List<Exposicao> exposicoes = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String v) {
        logradouro = v;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int v) {
        numero = v;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String v) {
        cep = v;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String v) {
        descricao = v;
    }

    public List<Exposicao> getExposicoes() {
        return exposicoes;
    }

    public void setExposicoes(List<Exposicao> v) {
        exposicoes = v;
    }
}
