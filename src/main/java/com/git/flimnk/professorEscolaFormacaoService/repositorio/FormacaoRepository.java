package com.git.flimnk.professorEscolaFormacaoService.repositorio;


import com.git.flimnk.professorEscolaFormacaoService.domain.formacao.Formacao;
import com.git.flimnk.professorEscolaFormacaoService.domain.professor.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FormacaoRepository extends JpaRepository<Formacao, Long> {

    Optional<Formacao> findByProfessor(Professor professor);
}