package br.edu.ifsp.scl.rede_museu.model.domain;

import jakarta.persistence.*;

@Entity
public class Premio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private int ano;

    @Column(length = 100)
    private String honorifico;
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_exposicao", nullable = false)
    private Exposicao exposicao;

    public Long getId() {
        return id;
    }

    public void setId(Long v) {
        id = v;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String v) {
        titulo = v;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int v) {
        ano = v;
    }

    public String getHonorifico() {
        return honorifico;
    }

    public void setHonorifico(String v) {
        honorifico = v;
    }

    public Exposicao getExposicao() {
        return exposicao;
    }

    public void setExposicao(Exposicao v) {
        exposicao = v;
    }
}
