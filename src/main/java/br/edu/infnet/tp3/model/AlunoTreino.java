package br.edu.infnet.tp3.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class AlunoTreino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @ManyToOne
    @JoinColumn(name = "treino_id")
    private Treino treino;

    @Temporal(TemporalType.DATE)
    private Date dataInicio;

    private String statusConclusao;

    public AlunoTreino() {}

    public AlunoTreino(Aluno aluno, Treino treino, Date dataInicio, String statusConclusao) {
        this.aluno = aluno;
        this.treino = treino;
        this.dataInicio = dataInicio;
        this.statusConclusao = statusConclusao;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Aluno getAluno() { return aluno; }
    public void setAluno(Aluno aluno) { this.aluno = aluno; }
    public Treino getTreino() { return treino; }
    public void setTreino(Treino treino) { this.treino = treino; }
    public Date getDataInicio() { return dataInicio; }
    public void setDataInicio(Date dataInicio) { this.dataInicio = dataInicio; }
    public String getStatusConclusao() { return statusConclusao; }
    public void setStatusConclusao(String statusConclusao) { this.statusConclusao = statusConclusao; }
}