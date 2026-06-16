package br.edu.infnet.tp3.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Plano {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Double valor;

    @OneToMany(mappedBy = "plano", cascade = CascadeType.ALL)
    private List<Aluno> alunos;

    public Plano() {}

    public Plano(String nome, Double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }
    public List<Aluno> getAlunos() { return alunos; }
    public void setAlunos(List<Aluno> alunos) { this.alunos = alunos; }
}