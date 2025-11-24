package com.git.flimnk.professorEscolaFormacaoService.service;


import com.git.flimnk.professorEscolaFormacaoService.domain.escola.Escola;
import com.git.flimnk.professorEscolaFormacaoService.domain.professor.Professor;
import com.git.flimnk.professorEscolaFormacaoService.domain.professor.dto.ProfessorCreateRequest;
import com.git.flimnk.professorEscolaFormacaoService.domain.professor.dto.ProfessorResponse;
import com.git.flimnk.professorEscolaFormacaoService.domain.professor.dto.ProfessorUpdateRequest;
import com.git.flimnk.professorEscolaFormacaoService.domain.vo.Cpf;
import com.git.flimnk.professorEscolaFormacaoService.domain.vo.Email;
import com.git.flimnk.professorEscolaFormacaoService.infra.Exception.DomainException;
import com.git.flimnk.professorEscolaFormacaoService.infra.Exception.ErrorCode;
import com.git.flimnk.professorEscolaFormacaoService.repositorio.ProfessorRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
public class ProfessorService {

    private final ProfessorRepository professorRepository;

    private final  EscolaService escolaService;


    @Transactional
    public ProfessorResponse criar(ProfessorCreateRequest request) {
        verificaDuplicacao(new Cpf(request.cpf()),new Email(request.email()), request.registro());


        Professor professor = new Professor(
                request.nome(),
                new Cpf(request.cpf()),
                new Email(request.email()),
                request.registro()

        );
       var escolas = buscarEscolasAtivasOuFalhar(request.escolasIds());

        escolas.forEach(escola -> {
            professor.adicionarEscola(escola);
            escola.adicionarProfessor(professor);
        });

        professorRepository.save(professor);



        return  new ProfessorResponse(professor);
    }
    @Transactional
    public ProfessorResponse atualizar(Long id, ProfessorUpdateRequest request) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Professor não encontrado com id: " + id));

        if(!professor.isAtivo()) throw  new DomainException(ErrorCode.PROFESSOR_INATIVO);

        if (request.email() != null &&
                professorRepository.existsByEmailAndIdNot(new Email(request.email()), id)) {
            throw  new DomainException(ErrorCode.PROFESSOR_INATIVO);
        }


        Set<Escola> novasEscolas = new HashSet<Escola>();
        if (request.escolasIds() != null && !request.escolasIds().isEmpty()) {
            novasEscolas = buscarEscolasAtivasOuFalhar(request.escolasIds());
        }


        professorRepository.save(professor);

        return new ProfessorResponse(professor);
    }
    public List<ProfessorResponse> buscarTodosAtivos() {


        try {

            return professorRepository.findAllByAtivoTrue().stream()
                    .map(ProfessorResponse::new)
                    .collect(Collectors.toList());

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }


    @Transactional
    public void deletar(Long id) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(" Professor não encontrado com id: " + id));

        professorRepository.delete(professor);
    }

    @Transactional(readOnly = true)
    public Professor buscarPorId(Long id) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(" Professor não encontrado com id: " + id));
        return  professor;
    }

    @Transactional(readOnly = true)
    public Professor buscarEvalidarPeloId(Long id) {
        System.out.println("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(" Professor não encontrado com id: " + id));
        if(!professor.isAtivo()) throw  new DomainException(ErrorCode.PROFESSOR_INATIVO);
        return  professor;
    }

    @Transactional(readOnly = true)
    public List<ProfessorResponse>buscarTodos() {
        return professorRepository.findAll().stream().map(ProfessorResponse::new)
                .collect(Collectors.toList());
    }


    @Transactional
    public void ativarProfessor(Long id ){
        var professor = professorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(" Professor não encontrado com id: " + id));
        professor.ativar();
        professorRepository.save(professor);
    }
    @Transactional
    public void desativarProfessor(Long id ){
        var professor = professorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(" Professor não encontrado com id: " + id));
        professor.desativar();
        professorRepository.save(professor);
    }

//    @Transactional(readOnly = true)
//    public List<ProfessorDisponibilidadeReportResponse> buscarRelatorioDisponibilidadeInteresse() {
//
//
//        List<Professor> professores = professorRepository.findAllByAtivoTrue();
//
//        List<ProfessorDisponibilidadeReportResponse> relatorio = new ArrayList<>();
//        System.out.println(professores);
//        professores.forEach(professor -> System.out.println(professor.getDisponibilidades()));
//        professores.forEach(professor -> System.out.println(professor.getPrioridades()));
//        for (Professor professor : professores) {
//
//            // O acesso a .getDisponibilidades() e .getPrioridades() AGORA É SEGURO
//            // porque os dados foram carregados no JOIN FETCH.
//
//            // 2. FILTRA E MAPPEIA OS HORÁRIOS
//            List<ProfessorHorario> horariosDisponiveis = professor.getDisponibilidades().stream()
//                    .filter(ProfessorHorario::isDisponivel)
//                    .sorted() // usa compareTo (ordem: MANHA < TARDE < NOITE)
//                    .collect(Collectors.toList());
//
//            horariosDisponiveis.forEach(ph -> ph.getHorario());
//            List<ProfessorHorarioResponseSimples> horariosResponse = horariosDisponiveis.stream()
//                    .map(ProfessorHorarioResponseSimples::new) // Usa o construtor do DTO
//                    .toList();
//
//            // 3. MAPPEIA AS PRIORIDADES (INTERESSES)
//            Set<Prioridade> prioridades = professor.getPrioridades();
//            List<PrioridadeResponseSimples> interessesResponse = prioridades.stream()
//                    .map(PrioridadeResponseSimples::new) // Usa o construtor do DTO
//                    .toList();
//
//            // 4. CRIA O DTO FINAL DO RELATÓRIO
//            relatorio.add(new ProfessorDisponibilidadeReportResponse(
//                    professor.getId(),
//                    professor.getNome(),
//                    professor.getEmail() != null ? professor.getEmail().getEndereco() : "Sem e-mail",
//                    professor.isAtivo(),
//                    horariosResponse,
//                    interessesResponse
//            ));
//        }
//
//
//        return relatorio;
//
//    }


    public  void  verificaDuplicacao(Cpf cpf , Email email,String registro){

        if (professorRepository.existsByCpf(cpf)) {
            throw new IllegalArgumentException("CPF já cadastrado");
        }

        if (professorRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        if (professorRepository.existsByRegistro(registro)) {
            throw new IllegalArgumentException("Registro já cadastrado");
        }
    }

    private Set<Escola> buscarEscolasAtivasOuFalhar(Set<Long> ids) {
        return ids.stream()
                .map(id -> {
                    Escola escola = escolaService.buscarPorId(id);
                    return escola;
                })
                .collect(Collectors.toSet());
    }

//
//    public void verificaSeProfessorPodeAtuarNaMatrizDiciplina(Professor professor , MatrizDisciplina matrizDisciplina) {
//        if(!professor.getEscolas().contains(matrizDisciplina.getMatriz()
//                .getCurso().getEscola())) throw  new DomainException(ErrorCode.PROFESSOR_INDIPONIVEL);
//    }

//    public List<Professor> findElegiveisByMatrizDisciplinaAndHorario(Long matrizDisciplinaId, Long horarioId) {
//        return  professorRepository.findElegiveisByMatrizDisciplinaAndHorario(matrizDisciplinaId,horarioId);
//    }


}
