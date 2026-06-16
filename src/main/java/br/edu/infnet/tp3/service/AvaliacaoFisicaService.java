package br.edu.infnet.tp3.service;

import br.edu.infnet.tp3.model.AvaliacaoFisica;
import br.edu.infnet.tp3.repository.AvaliacaoFisicaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AvaliacaoFisicaService {

    private final AvaliacaoFisicaRepository avaliacaoFisicaRepository;

    public AvaliacaoFisicaService(AvaliacaoFisicaRepository avaliacaoFisicaRepository) {
        this.avaliacaoFisicaRepository = avaliacaoFisicaRepository;
    }

    public AvaliacaoFisica cadastrarAvaliacao(AvaliacaoFisica avaliacao) {
        return avaliacaoFisicaRepository.save(avaliacao);
    }

    public List<AvaliacaoFisica> listarPorAluno(Long alunoId) {
        return avaliacaoFisicaRepository.findByAlunoId(alunoId);
    }
}