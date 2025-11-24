package com.git.flimnk.professorEscolaFormacaoService.infra.Tratador;

import com.git.flimnk.professorEscolaFormacaoService.infra.Exception.DomainException;
import com.git.flimnk.professorEscolaFormacaoService.infra.Exception.ProblemDetailFactory;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private record ErrorDetails(
            Instant timestamp,
            HttpStatus status,
            String error,
            String message,
            String path
    ) {}

    // ------------------------------------------------------------------------------------------
    // 1. TRATAMENTO DE ERROS DE VALIDAÇÃO DE ENTRADA (BAD REQUEST - 400)
    // Lida com @Valid ou @Validated no DTO, onde o Spring detecta erros.
    // ------------------------------------------------------------------------------------------

    @ExceptionHandler(DomainException.class)
    public ResponseEntity<ProblemDetail> handleDomainException(DomainException ex, HttpServletRequest request) {
        var code = ex.getErrorCode();
        var traceId = MDC.get("traceId");
        var problem = ProblemDetailFactory.fromErrorCode(code, traceId, request.getRequestURI());

        return ResponseEntity
                .status(code.getStatus())
                .header("Content-Type", "application/problem+json")
                .body(problem);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDetails> handleValidationErrors(
            MethodArgumentNotValidException ex,

            HttpServletRequest request
    ) {
        // Coleta e formata as mensagens de erro de validação
        String detailedMessage = ex.getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining("; "));

        HttpStatus status = HttpStatus.BAD_REQUEST;

        return ResponseEntity.status(status).body(new ErrorDetails(
                Instant.now(),
                status,
                "Validation Error",
                "Erros de validação nos campos: " + detailedMessage,
                request.getRequestURI()
        ));
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneral(Exception ex) {
        Map<String, String> error = new HashMap<>();
        error.put("erro", "Erro interno do servidor");
        error.put("mensagem", "Error: " + ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
    // ------------------------------------------------------------------------------------------
    // 2. TRATAMENTO DE EXCEÇÕES DE DOMÍNIO (NEGÓCIO) (BAD REQUEST/CONFLICT - 400/409)
    // Lida com suas exceções específicas que indicam falha na regra de negócio.
    // ------------------------------------------------------------------------------------------

}