package com.git.flimnk.professorEscolaFormacaoService.domain.formacao.dto;



import com.git.flimnk.professorEscolaFormacaoService.domain.formacao.CategoriaDaTitulacao;

import java.time.LocalDate;

public record FormacaoUpdateRequest(
        String nomeCurso,
        LocalDate anoConclusao,
        String nomeInstituicao,
        CategoriaDaTitulacao categoria

) {}
