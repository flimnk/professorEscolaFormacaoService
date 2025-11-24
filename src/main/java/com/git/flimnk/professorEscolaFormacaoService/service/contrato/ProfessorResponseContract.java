package com.git.flimnk.professorEscolaFormacaoService.service.contrato;

import com.git.flimnk.professorEscolaFormacaoService.domain.professor.Professor;
import lombok.Getter;

import java.util.List;
@Getter

public class ProfessorResponseContract {
    private Long id;
    private boolean ativo;
    private List<Long> escolasPermitidas;

    public ProfessorResponseContract() {}
    public ProfessorResponseContract(Professor p ) {
        this.ativo = p.isAtivo();
        this.id = p.getId();
        this.escolasPermitidas = p.getEscolas().stream().map(escola -> escola.getId()).toList();
    }
    public ProfessorResponseContract(Long id, boolean ativo, List<Long> escolasPermitidas) {
        this.id = id;
        this.ativo = ativo;
        this.escolasPermitidas = escolasPermitidas;
    }

    // getters e setters
}
