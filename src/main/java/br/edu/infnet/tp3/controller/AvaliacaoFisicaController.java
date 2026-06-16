package br.edu.infnet.tp3.controller;

import br.edu.infnet.tp3.model.AvaliacaoFisica;
import br.edu.infnet.tp3.service.AvaliacaoFisicaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/avaliacoes")
public class AvaliacaoFisicaController {

    private final AvaliacaoFisicaService avaliacaoFisicaService;

    public AvaliacaoFisicaController(AvaliacaoFisicaService avaliacaoFisicaService) {
        this.avaliacaoFisicaService = avaliacaoFisicaService;
    }

    @PostMapping
    public ResponseEntity<AvaliacaoFisica> cadastrar(@RequestBody AvaliacaoFisica avaliacao) {
        return ResponseEntity.ok(avaliacaoFisicaService.cadastrarAvaliacao(avaliacao));
    }

    @GetMapping("/aluno/{alunoId}")
    public ResponseEntity<List<AvaliacaoFisica>> listarPorAluno(@PathVariable Long alunoId) {
        return ResponseEntity.ok(avaliacaoFisicaService.listarPorAluno(alunoId));
    }
}