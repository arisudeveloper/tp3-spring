package br.edu.infnet.tp3.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Instrutor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String cref;

    @OneToMany(mappedBy = "instrutor", cascade = CascadeType.ALL)
    private List<Treino> treinos;

    public Instrutor() {}

    public Instrutor(String nome, String cref) {
        this.nome = nome;
        this.cref = cref;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCref() { return cref; }
    public void setCref(String cref) { this.cref = cref; }
    public List<Treino> getTreinos() { return treinos; }
    public void setTreinos(List<Treino> treinos) { this.treinos = treinos; }
}