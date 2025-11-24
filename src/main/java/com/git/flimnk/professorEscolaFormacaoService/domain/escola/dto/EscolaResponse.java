package com.git.flimnk.professorEscolaFormacaoService.domain.escola.dto;


import com.git.flimnk.professorEscolaFormacaoService.domain.escola.CategoriaEscola;
import com.git.flimnk.professorEscolaFormacaoService.domain.escola.Escola;
import com.git.flimnk.professorEscolaFormacaoService.domain.professor.dto.ProfessorResponseSimples;

import java.util.Set;
import java.util.stream.Collectors;

public record EscolaResponse(
        Long id,
        CategoriaEscola categoriaEscola,
        boolean ativo,
//        Set<Long> cursoIds,
        Set<ProfessorResponseSimples> professores
) {
    public EscolaResponse(Escola escola) {
        this(
            escola.getId(),
            escola.getCategoriaEscola(),
            escola.isAtivo(),
//            escola.getCursos().stream().map(curso -> curso.getId()).collect(Collectors.toSet()),
            escola.getProfessores().stream().map(ProfessorResponseSimples::new).collect(Collectors.toSet()));

    }
}