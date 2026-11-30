package br.edu.ifsp.scl.rede_museu.model.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Exposicao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 200, nullable = false)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(nullable = false)
    private LocalDate data_inicio;

    @Column(nullable = false)
    private LocalDate data_termino;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_curador", nullable = false)
    private Curador curador;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_museu", nullable = false)
    private Museu museu;

    @OneToMany(mappedBy = "exposicao")
    @JsonIgnore
    private List<Obra> obras = new ArrayList<>();
    
    @OneToMany(mappedBy = "exposicao")
    @JsonIgnore
    private List<Premio> premios = new ArrayList<>();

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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String v) {
        descricao = v;
    }

    public LocalDate getData_inicio() {
        return data_inicio;
    }

    public void setData_inicio(LocalDate v) {
        data_inicio = v;
    }

    public LocalDate getData_termino() {
        return data_termino;
    }

    public void setData_termino(LocalDate v) {
        data_termino = v;
    }

    public Curador getCurador() {
        return curador;
    }

    public void setCurador(Curador v) {
        curador = v;
    }

    public Museu getMuseu() {
        return museu;
    }

    public void setMuseu(Museu v) {
        museu = v;
    }

    public List<Obra> getObras() {
        return obras;
    }

    public void setObras(List<Obra> v) {
        obras = v;
    }

    public List<Premio> getPremios() {
        return premios;
    }

    public void setPremios(List<Premio> v) {
        premios = v;
    }
}
