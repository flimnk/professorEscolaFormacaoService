package com.git.flimnk.professorEscolaFormacaoService.service;

import com.git.flimnk.professorEscolaFormacaoService.domain.formacao.Formacao;
import com.git.flimnk.professorEscolaFormacaoService.domain.formacao.dto.FormacaoCreateRequest;
import com.git.flimnk.professorEscolaFormacaoService.domain.formacao.dto.FormacaoResponse;
import com.git.flimnk.professorEscolaFormacaoService.domain.formacao.dto.FormacaoUpdateRequest;
import com.git.flimnk.professorEscolaFormacaoService.domain.professor.Professor;
import com.git.flimnk.professorEscolaFormacaoService.infra.Exception.DomainException;
import com.git.flimnk.professorEscolaFormacaoService.infra.Exception.ErrorCode;
import com.git.flimnk.professorEscolaFormacaoService.repositorio.FormacaoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@Transactional
@AllArgsConstructor
public class FormacaoService {

    private final FormacaoRepository formacaoRepository;
    private final ProfessorService professorService;
    private final SecurityUtil securityUtil;

    @Transactional
    public FormacaoResponse criar(FormacaoCreateRequest request) {
        Professor professor = buscaEVerificaProfessor();

        if (professor.getFormacao() != null)
            throw new DomainException(ErrorCode.PROFESSOR_JA_POSSUI_FORMACAO);

        Formacao formacao = new Formacao(
                request.nomeCurso(),
                request.anoConclusao(),
                request.nomeInstituicao(),
                request.categoria(),
                professor
        );

        formacaoRepository.save(formacao);
        return new FormacaoResponse(formacao);
    }

    @Transactional(readOnly = true)
    public List<FormacaoResponse> buscarTodos() {
        return formacaoRepository.findAll()
                .stream()
                .map(FormacaoResponse::new)
                .toList();
    }

    @Transactional(readOnly = true)
    public Formacao buscarPorId(Long id) {
        return formacaoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Formação não encontrada com id: " + id));
    }

    @Transactional(readOnly = true)
    public FormacaoResponse buscarMinhasFormacoes() {
        var professor = buscaEVerificaProfessor();
        Formacao formacao = formacaoRepository.findByProfessor(professor)
                .orElseThrow(() -> new EntityNotFoundException("Formação não encontrada para professor: " + professor.getId()));
        return new FormacaoResponse(formacao);
    }

    @Transactional
    public FormacaoResponse atualizar(FormacaoUpdateRequest request) {
        var professor = buscaEVerificaProfessor();

        if (professor.getFormacao() == null)
            throw new DomainException(ErrorCode.PROFESSOR_NAO_POSSUI_FORMACAO);

        professor.getFormacao().atualizar(request);

        return new FormacaoResponse(professor.getFormacao());
    }

    @Transactional
    public void deletar(Long id) {
        var professor = buscaEVerificaProfessor();
        Formacao formacao = formacaoRepository.findByProfessor(professor)
                .orElseThrow(() -> new EntityNotFoundException("Formação não encontrada para professor: " + professor.getId()));

        formacaoRepository.delete(formacao);
        professor.setFormacao(null);
    }

    private Professor buscaEVerificaProfessor() {
        Long professorId = securityUtil.getProfessorId(); // pega do token
        System.out.println(professorId);
        Professor professor = professorService.buscarPorId(professorId);

        if (!professor.isAtivo())
            throw new DomainException(ErrorCode.PROFESSOR_INATIVO);

        return professor;
    }
}
