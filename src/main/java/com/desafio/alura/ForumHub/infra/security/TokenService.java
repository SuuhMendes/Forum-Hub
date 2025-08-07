package com.desafio.alura.ForumHub.infra.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.desafio.alura.ForumHub.domain.usuario.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Service
public class TokenService {


    @Value("${jwt.secret}")
    private String secret;

    public String gerarToken(Usuario user) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.create()
                    .withIssuer("Api ForumHub")
                    .withSubject(user.getUsername())
                    .withExpiresAt(dataExpiracao())
                    .withClaim("id", user.getId())
                    .sign(algorithm);
        } catch (
                JWTCreationException exception) {
            throw new RuntimeException("Erro na Geração de token", exception);

        }

    }

    public String obterDadosDoToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm)
                    .withIssuer("Api ForumHub")
                    .build().verify(token)
                    .getSubject();

        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private Instant dataExpiracao() {
        return LocalDateTime.now().plusHours(2).atZone(ZoneId.systemDefault()).toInstant();
    }
}

