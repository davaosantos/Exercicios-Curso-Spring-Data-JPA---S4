package com.mballem.tarefas.jpa.service;

import com.mballem.tarefas.jpa.domain.Aluno;
import com.mballem.tarefas.jpa.dto.AlunoArmarioDto;
import com.mballem.tarefas.jpa.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    /**
     * TESTE 9 - Complete o metodo com a operação solicitada
     */

    @Transactional(readOnly = true)
    public List<Aluno> findByIds(List<Long> ids) {
        return this.alunoRepository.findAllById(ids);
    }

    /**
     * TESTE 10 - Complete o metodo com a operação solicitada
     */
    @Transactional(readOnly = true)
    public boolean isExists(Long id) {
        return this.alunoRepository.existsById(id);
    }

    /**
     * TESTE 11 - Complete o metodo com a operação solicitada
     */
    @Transactional(readOnly = true)
    public List<Aluno> findByPrimeiroNome(String nome, String order) {
        Sort sortOrdem = Sort.by(Sort.Direction.fromString(order), "nome");
        return this.alunoRepository.findByPrimeiroNome(nome, sortOrdem);
    }

    /**
     * TESTE 12 - Complete o metodo com a operação solicitada
     */
    @Transactional(readOnly = true)
    public List<AlunoArmarioDto> findByMatriculas(List<String> matriculas) {
        Sort sortByAnoLetivoDesc = Sort.by(Sort.Direction.DESC, "anoLetivo").and(Sort.by(Sort.Direction.ASC, "nome"));
        return this.alunoRepository.findByMatriculas(matriculas, sortByAnoLetivoDesc);
    }

    /**
     * TESTE 13 - Complete o metodo com a operação solicitada
     */
    @Transactional(readOnly = false)
    public List<Aluno> findAndRemoveAlunosSemArmarios() {

        List<Aluno> alunosIterableSemArmario = this.alunoRepository.findAllAlunosSemArmario();
        this.alunoRepository.deleteAllInBatch(alunosIterableSemArmario);
        return alunosIterableSemArmario;

    }


}
