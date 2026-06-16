package br.edu.infnet.tp3.repository;

import br.edu.infnet.tp3.model.AlunoTreino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoTreinoRepository extends JpaRepository<AlunoTreino, Long> {
}