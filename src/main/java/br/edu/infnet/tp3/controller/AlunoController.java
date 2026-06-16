package br.edu.infnet.tp3.controller;

import br.edu.infnet.tp3.model.Aluno;
import br.edu.infnet.tp3.service.AcademiaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AcademiaService academiaService;

    public AlunoController(AcademiaService academiaService) {
        this.academiaService = academiaService;
    }

    @PostMapping
    public ResponseEntity<Aluno> cadastrar(@RequestBody Aluno aluno) {
        return ResponseEntity.ok(academiaService.cadastrarAluno(aluno));
    }

    @GetMapping
    public ResponseEntity<List<Aluno>> listarAtivos() {
        return ResponseEntity.ok(academiaService.listarAlunosAtivos());
    }

    @GetMapping("/ranking")
    public ResponseEntity<List<Object[]>> obterRanking() {
        return ResponseEntity.ok(academiaService.obterRankingAlunos());
    }
}