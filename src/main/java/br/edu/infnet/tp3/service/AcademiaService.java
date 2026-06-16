package br.edu.infnet.tp3.service;

import br.edu.infnet.tp3.model.Aluno;
import br.edu.infnet.tp3.model.Instrutor;
import br.edu.infnet.tp3.model.Treino;
import br.edu.infnet.tp3.repository.AlunoRepository;
import br.edu.infnet.tp3.repository.InstrutorRepository;
import br.edu.infnet.tp3.repository.TreinoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AcademiaService {

    private final AlunoRepository alunoRepository;
    private final TreinoRepository treinoRepository;
    private final InstrutorRepository instrutorRepository;

    public AcademiaService(AlunoRepository alunoRepository, TreinoRepository treinoRepository, InstrutorRepository instrutorRepository) {
        this.alunoRepository = alunoRepository;
        this.treinoRepository = treinoRepository;
        this.instrutorRepository = instrutorRepository;
    }

    public Aluno cadastrarAluno(Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    public List<Aluno> listarAlunosAtivos() {
        return alunoRepository.findByAtivoTrue();
    }

    public Treino cadastrarTreino(Treino treino, Long instrutorId) {
        Instrutor instrutor = instrutorRepository.findById(instrutorId)
                .orElseThrow(() -> new RuntimeException("Instrutor não encontrado"));
        treino.setInstrutor(instrutor);
        return treinoRepository.save(treino);
    }

    public List<Object[]> obterRankingAlunos() {
        return alunoRepository.buscarRankingAlunos();
    }
}