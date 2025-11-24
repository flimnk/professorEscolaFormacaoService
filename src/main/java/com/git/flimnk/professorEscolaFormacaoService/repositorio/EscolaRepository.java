package com.git.flimnk.professorEscolaFormacaoService.repositorio;


import com.git.flimnk.professorEscolaFormacaoService.domain.escola.CategoriaEscola;
import com.git.flimnk.professorEscolaFormacaoService.domain.escola.Escola;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EscolaRepository extends JpaRepository<Escola, Long> {
    boolean existsByCategoriaEscola(CategoriaEscola categoriaEscola);
    List<Escola> findAllByAtivoTrue();


}