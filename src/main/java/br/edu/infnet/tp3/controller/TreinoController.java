package br.edu.infnet.tp3.controller;

import br.edu.infnet.tp3.model.Treino;
import br.edu.infnet.tp3.service.AcademiaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/treinos")
public class TreinoController {

    private final AcademiaService academiaService;

    public TreinoController(AcademiaService academiaService) {
        this.academiaService = academiaService;
    }

    @PostMapping("/instrutor/{instrutorId}")
    public ResponseEntity<Treino> cadastrar(@RequestBody Treino treino, @PathVariable Long instrutorId) {
        return ResponseEntity.ok(academiaService.cadastrarTreino(treino, instrutorId));
    }
}