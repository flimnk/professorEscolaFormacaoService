package com.git.flimnk.professorEscolaFormacaoService.domain.professor.dto;


import com.git.flimnk.professorEscolaFormacaoService.domain.professor.Professor;

public record ProfessorResponseSimples(
        Long id,
        String nome,
        String cpf

) {
    public ProfessorResponseSimples(Professor professor){
        this(professor.getId(), professor.getNome(), professor.getCpf().getNumero());
    }
}