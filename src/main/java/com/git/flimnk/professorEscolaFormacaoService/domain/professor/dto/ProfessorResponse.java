package com.git.flimnk.professorEscolaFormacaoService.domain.professor.dto;
import com.git.flimnk.professorEscolaFormacaoService.domain.escola.dto.EscolaResponseSimples;
import com.git.flimnk.professorEscolaFormacaoService.domain.professor.Professor;

import java.util.Set;
import java.util.stream.Collectors;

public record ProfessorResponse(
        Long id,
        String nome,
        String cpf,
        String email,
        String registro,
        Boolean ativo,
        Set<EscolaResponseSimples> escolas
) {
    public  ProfessorResponse(Professor professor){
        this(professor.getId(), professor.getNome(), professor.getCpf().getNumero(),professor.getEmail().getEndereco(),
                professor.getRegistro(), professor.isAtivo(), professor.getEscolas().stream().map(EscolaResponseSimples::new).collect(Collectors.toSet()));
    }
}