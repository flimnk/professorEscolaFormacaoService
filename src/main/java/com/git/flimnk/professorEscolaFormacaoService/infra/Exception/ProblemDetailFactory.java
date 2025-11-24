package com.git.flimnk.professorEscolaFormacaoService.infra.Exception;


import org.springframework.http.ProblemDetail;

import java.net.URI;

public class ProblemDetailFactory {

    public static ProblemDetail fromErrorCode(ErrorCode code, String traceId, String path) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(code.getStatus(), code.getMessage());
        problem.setTitle(code.getCode());
        problem.setType(URI.create("https://api.seuprojeto.com/errors/" + code.getCode()));
        problem.setProperty("traceId", traceId);
        problem.setProperty("path", path);
        return problem;
    }
}
