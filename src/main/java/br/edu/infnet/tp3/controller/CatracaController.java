package br.edu.infnet.tp3.controller;

import br.edu.infnet.tp3.service.AcessoCatracaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/catraca")
public class CatracaController {

    private final AcessoCatracaService acessoCatracaService;

    public CatracaController(AcessoCatracaService acessoCatracaService) {
        this.acessoCatracaService = acessoCatracaService;
    }

    @PostMapping("/gerar-token")
    public ResponseEntity<String> gerarToken(@RequestBody Map<String, Object> payload) {
        String token = (String) payload.get("token");
        Long alunoId = Long.valueOf(payload.get("alunoId").toString());
        acessoCatracaService.gerarTokenAcesso(token, alunoId);
        return ResponseEntity.ok("Token valido por 5 minutos.");
    }

    @GetMapping("/validar-token/{token}")
    public ResponseEntity<Map<String, Boolean>> validarToken(@PathVariable String token) {
        boolean ativo = acessoCatracaService.validarToken(token);
        return ResponseEntity.ok(Map.of("ativo", ativo));
    }
}