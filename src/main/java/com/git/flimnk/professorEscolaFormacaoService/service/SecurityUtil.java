package com.git.flimnk.professorEscolaFormacaoService.service;

import io.jsonwebtoken.Claims;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtil {

    public Claims getClaims() {
        return (Claims) SecurityContextHolder.getContext()
                .getAuthentication()
                .getDetails();
    }

    public Long getProfessorId() {
        Claims claims = getClaims();

        return claims.get("professorId", Long.class);

    }
}
