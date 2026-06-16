package br.edu.infnet.tp3.repository;

import br.edu.infnet.tp3.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    List<Aluno> findByAtivoTrue();

    @Query("SELECT at.aluno, COUNT(at) FROM AlunoTreino at WHERE at.statusConclusao = 'CONCLUIDO' GROUP BY at.aluno ORDER BY COUNT(at) DESC")
    List<Object[]> buscarRankingAlunos();
}