package br.edu.ifsp.scl.rede_museu.model.domain;

import jakarta.persistence.*;

@Entity
public class Obra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private int ano;

    @Column(nullable = false, length = 120)
    private String movimento;

    @Column(nullable = false, length = 80)
    private String designacao;

    @Column(nullable = false)
    private double altura;

    @Column(nullable = false)
    private double comprimento;

    private Double profundidade;

    @Column(length = 150, nullable = false)
    private String artista;
    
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

    public String getMovimento() {
        return movimento;
    }

    public void setMovimento(String v) {
        movimento = v;
    }

    public String getDesignacao() {
        return designacao;
    }

    public void setDesignacao(String v) {
        designacao = v;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double v) {
        altura = v;
    }

    public double getComprimento() {
        return comprimento;
    }

    public void setComprimento(double v) {
        comprimento = v;
    }

    public Double getProfundidade() {
        return profundidade;
    }

    public void setProfundidade(Double v) {
        profundidade = v;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String v) {
        artista = v;
    }

    public Exposicao getExposicao() {
        return exposicao;
    }

    public void setExposicao(Exposicao v) {
        exposicao = v;
    }
}
