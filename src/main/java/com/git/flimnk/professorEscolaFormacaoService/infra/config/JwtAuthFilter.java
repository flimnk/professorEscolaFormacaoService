package com.git.flimnk.professorEscolaFormacaoService.infra.config;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtAuthFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        System.out.println("=== JWT Filter START ===");

        String authHeader = request.getHeader("Authorization");
        System.out.println("Authorization header: " + authHeader);

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.out.println("Header inválido ou ausente. Liberando filtro sem autenticação.");
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);
        System.out.println("Token extraído: " + token);

        Claims claims;
        try {
            claims = jwtUtil.extractAllClaims(token);
            System.out.println("Claims extraídas: " + claims);
        } catch (Exception e) {
            System.out.println("Falha ao decodificar token: " + e.getMessage());
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String role = claims.get("role", String.class);
        String userEmail = claims.getSubject();

        System.out.println("Usuário: " + userEmail + ", Role: " + role);

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        userEmail,
                        null,
                        List.of(() -> role)
                );

        authentication.setDetails(claims);

        SecurityContextHolder.getContext().setAuthentication(authentication);
        System.out.println("Autenticação populada no SecurityContextHolder.");

        filterChain.doFilter(request, response);

        System.out.println("=== JWT Filter END ===");
    }
}
