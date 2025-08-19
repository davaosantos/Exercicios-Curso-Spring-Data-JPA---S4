package com.mballem.tarefas.jpa.repository;

import com.mballem.tarefas.jpa.domain.Aluno;
import com.mballem.tarefas.jpa.dto.AlunoArmarioDto;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    @Query("select a from Aluno a where a.nome like :nome%")
    List<Aluno> findByPrimeiroNome(@Param("nome") String nome, Sort sortOrdem);

    @Query("select a.armario.numero as numero, a.anoLetivo as anoLetivo, a.nome as nome, a.matricula as matricula" +
            " from Aluno a where a.matricula IN (:matriculas)")
    List<AlunoArmarioDto> findByMatriculas(List<String> matriculas, Sort sortByAnoLetivoDesc);

    @Query("select a from Aluno a where a.armario is null")
    List<Aluno> findAllAlunosSemArmario();
}
