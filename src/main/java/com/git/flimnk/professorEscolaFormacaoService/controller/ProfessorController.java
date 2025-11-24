package com.git.flimnk.professorEscolaFormacaoService.controller;



import com.git.flimnk.professorEscolaFormacaoService.domain.professor.Professor;
import com.git.flimnk.professorEscolaFormacaoService.domain.professor.dto.ProfessorCreateRequest;
import com.git.flimnk.professorEscolaFormacaoService.domain.professor.dto.ProfessorResponse;
import com.git.flimnk.professorEscolaFormacaoService.domain.professor.dto.ProfessorUpdateRequest;
import com.git.flimnk.professorEscolaFormacaoService.service.ProfessorService;
import com.git.flimnk.professorEscolaFormacaoService.service.contrato.ProfessorResponseContract;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/professores")
public class ProfessorController {

    private final ProfessorService professorService;
//    private final AlocacaoService alocacaoService;


    // 1. CADASTRO (Item 1.2: Ação exclusiva do Administrador)
    @PostMapping

    public ResponseEntity<ProfessorResponse> criar(
            @RequestBody @Valid ProfessorCreateRequest request
    ) {
        ProfessorResponse response = professorService.criar(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 2. CONSULTAS GERAIS (Admin pode ver todos; Professor só vê ativos, se necessário)

    // Listar TODOS (Admin apenas)
    @GetMapping

    public ResponseEntity<List<ProfessorResponse>> buscarTodos() {

        List<ProfessorResponse> professores = professorService.buscarTodos();

        return ResponseEntity.ok(professores);
    }


    @GetMapping("/ativos")

    public ResponseEntity<List<ProfessorResponse>> buscarTodosAtivos() {
        List<ProfessorResponse> professoresAtivos = professorService.buscarTodosAtivos();
        return ResponseEntity.ok(professoresAtivos);
    }

    // 3. CONSULTA POR ID (Admin vê qualquer um; Professor vê apenas o seu)
    @GetMapping("/{id}")
    public ResponseEntity<ProfessorResponse> buscarPorId(@PathVariable Long id) {
        Professor professor = professorService.buscarPorId(id);
        return ResponseEntity.ok(new ProfessorResponse(professor));
    }

    @GetMapping("/validar/{id}")
    public ResponseEntity<ProfessorResponseContract> buscarEvalidarPorId(@PathVariable Long id) {
        System.out.println("AAAAAAAAAAAAAAAAAAAAAAAAA1.-");
        Professor professor = professorService.buscarEvalidarPeloId(id);
        return ResponseEntity.ok(new ProfessorResponseContract(professor));
    }



    @PatchMapping("/{id}")

    public ResponseEntity<ProfessorResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid ProfessorUpdateRequest request
    ) {
        ProfessorResponse response = professorService.atualizar(id, request);
        return ResponseEntity.ok(response);
    }


    @PutMapping("/{id}/ativar")

    public ResponseEntity<Void> ativarProfessor(@PathVariable Long id) {
        professorService.ativarProfessor(id);
        return ResponseEntity.noContent().build();
    }


    @PutMapping("/{id}/desativar")

    public ResponseEntity<Void> desativarProfessor(@PathVariable Long id) {
        professorService.desativarProfessor(id);
        return ResponseEntity.noContent().build();
    }

    // Exclusão (Geralmente evitada, mas mantida para CRUD completo, exclusivo do Admin)
    @DeleteMapping("/{id}")

    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        professorService.deletar(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/ativo/{id}")
    public ResponseEntity<Boolean> isAtivo(@PathVariable Long id) {
        return ResponseEntity.ok(professorService.buscarPorId(id).isAtivo());
    }
//    @GetMapping("/relatorio-disponibilidade")
//    public ResponseEntity<List<ProfessorDisponibilidadeReportResponse>> buscarRelatorioDisponibilidade() {
//        List<ProfessorDisponibilidadeReportResponse> relatorio = professorService.buscarRelatorioDisponibilidadeInteresse();
//
//        return ResponseEntity.ok(relatorio);
//
//    }
//
//    @GetMapping("/elegiveis")
//    public ResponseEntity<List<ProfessorResponse>> buscarProfessoresElegiveis(
//            @RequestParam(name = "matrizDisciplinaId") Long matrizDisciplinaId,
//            @RequestParam(name = "horarioId") Long horarioId
//    ) {
//        try {
//            List<ProfessorResponse> professores = alocacaoService.buscarProfessoresElegiveis(matrizDisciplinaId, horarioId);
//
//            if (professores.isEmpty()) {
//                return ResponseEntity.noContent().build(); // Retorna 204 No Content se a lista estiver vazia
//            }
//
//            return ResponseEntity.ok(professores); // Retorna 200 OK com a lista
//
//        } catch (EntityNotFoundException e) {
//            // Se a MD ou Horário não existirem (validação no Service)
//            return ResponseEntity.badRequest().build(); // Retorna 400 Bad Request
//        }
//        // Você po
//    }
}