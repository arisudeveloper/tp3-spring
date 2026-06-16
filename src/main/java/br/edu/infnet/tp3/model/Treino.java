package br.edu.infnet.tp3.model;

import jakarta.persistence.*;

@Entity
public class Treino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeTreino;
    private String focoPrincipal;

    @ManyToOne
    @JoinColumn(name = "instrutor_id")
    private Instrutor instrutor;

    public Treino() {}

    public Treino(String nomeTreino, String focoPrincipal, Instrutor instrutor) {
        this.nomeTreino = nomeTreino;
        this.focoPrincipal = focoPrincipal;
        this.instrutor = instrutor;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomeTreino() { return nomeTreino; }
    public void setNomeTreino(String nomeTreino) { this.nomeTreino = nomeTreino; }
    public String getFocoPrincipal() { return focoPrincipal; }
    public void setFocoPrincipal(String focoPrincipal) { this.focoPrincipal = focoPrincipal; }
    public Instrutor getInstrutor() { return instrutor; }
    public void setInstrutor(Instrutor instrutor) { this.instrutor = instrutor; }
}