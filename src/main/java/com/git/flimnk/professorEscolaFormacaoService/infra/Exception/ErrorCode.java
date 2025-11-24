package com.git.flimnk.professorEscolaFormacaoService.infra.Exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {

    PROFESSOR_JA_EXISTE("PROFESSOR_JA_EXISTE", "Professor já cadastrado",HttpStatus.CONFLICT),
    PROFESSOR_HORARIO_JA_EXISTE("PROFESSOR_HORARIO_JA_EXISTE", "Professor horario já cadastrado",HttpStatus.CONFLICT),
    ESCOLA_INATIVA("ESCOLA_INATIVA", "A escola está inativa", HttpStatus.UNPROCESSABLE_ENTITY),
    CPF_INVALIDO("CPF_INVALIDO", "CPF inválido", HttpStatus.BAD_REQUEST),
    TURMA_JA_EXISTE("TURMA_JA_EXISTE","Turma já existe",HttpStatus.CONFLICT),
    ERRO_INTERNO("ERRO_INTERNO", "Erro interno inesperado", HttpStatus.INTERNAL_SERVER_ERROR),
    ESCOLA_JA_EXISTE("ESCOLA_JA_EXISTE", "Escola já cadastrada",HttpStatus.CONFLICT),
    PROFESSOR_JA_POSSUI_FORMACAO("PROFESSOR_JA_POSSUI_FORMCAO","Professor ja possui formação",HttpStatus.CONFLICT),
    PROFESSOR_INATIVO("PROFESSOR_INATIVO","Professor  inativo",HttpStatus.CONFLICT),
    PROFESSOR_NAO_POSSUI_FORMACAO("PROFESSOR_NAO_POSSUI_FORMCAO","Professor ja possui formação",HttpStatus.CONFLICT),
    PROFESSOR_INDIPONIVEL("PROFESSOR_INDISPONIVEL","Professor Indisponivel",HttpStatus.UNPROCESSABLE_ENTITY),
    EMAIL_INVALIDO("EMAIL_INVALIDO", "Formato de e-mail inválido", HttpStatus.UNPROCESSABLE_ENTITY);


    private final String code;
    private final String message;
    private final HttpStatus status;

    ErrorCode(String code, String message, HttpStatus status) {
        this.code = code;
        this.message = message;
        this.status = status;
    }

    public String getCode() { return code; }
    public String getMessage() { return message; }
    public HttpStatus getStatus() { return status; }
}
