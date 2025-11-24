package com.git.flimnk.professorEscolaFormacaoService.domain.escola.dto;


import com.git.flimnk.professorEscolaFormacaoService.domain.escola.CategoriaEscola;
import jakarta.validation.constraints.NotNull;

public record EscolaCreateRequest(
        @NotNull(message = "A categoria da escola é obrigatória")
        CategoriaEscola categoriaEscola
) {}