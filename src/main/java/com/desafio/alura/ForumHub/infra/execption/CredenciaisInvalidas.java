package com.desafio.alura.ForumHub.infra.execption;

public class CredenciaisInvalidas extends RuntimeException {
    public CredenciaisInvalidas() {
        super("Email ou senha inválidos");
    }
}
