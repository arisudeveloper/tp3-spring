package br.edu.infnet.tp3.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import java.util.concurrent.TimeUnit;

@Service
public class AcessoCatracaService {

    private final RedisTemplate<String, String> redisTemplate;

    public AcessoCatracaService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void gerarTokenAcesso(String token, Long alunoId) {
        redisTemplate.opsForValue().set(token, alunoId.toString(), 5, TimeUnit.MINUTES);
    }

    public boolean validarToken(String token) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(token));
    }
}