package com.git.flimnk.professorEscolaFormacaoService.domain.escola.dto;


import com.git.flimnk.professorEscolaFormacaoService.domain.escola.CategoriaEscola;
import com.git.flimnk.professorEscolaFormacaoService.domain.escola.Escola;

public record EscolaResponseSimples(
        Long id,
        CategoriaEscola categoriaEscola

) {
    public  EscolaResponseSimples (Escola escola){
        this(escola.getId(),escola.getCategoriaEscola());
    }

}