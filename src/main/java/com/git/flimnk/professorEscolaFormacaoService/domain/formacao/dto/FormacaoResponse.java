package com.git.flimnk.professorEscolaFormacaoService.domain.formacao.dto;


import com.git.flimnk.professorEscolaFormacaoService.domain.formacao.CategoriaDaTitulacao;
import com.git.flimnk.professorEscolaFormacaoService.domain.formacao.Formacao;
import com.git.flimnk.professorEscolaFormacaoService.domain.professor.dto.ProfessorResponseSimples;

import java.time.LocalDate;

public record FormacaoResponse(
        Long id,
        String nomeCurso,
        LocalDate anoConclusao,
        String nomeInstituicao,
        CategoriaDaTitulacao categoria,
        ProfessorResponseSimples professorResponse
) {
    public FormacaoResponse(Formacao formacao) {
        this(formacao.getId(),
             formacao.getNomeCurso(),
             formacao.getAnoConclusao(),
             formacao.getNomeInstituicao(),
             formacao.getCategoria(),
             new ProfessorResponseSimples(formacao.getProfessor())   );
    }
}
