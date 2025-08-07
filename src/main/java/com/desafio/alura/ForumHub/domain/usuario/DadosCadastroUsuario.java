package com.desafio.alura.ForumHub.domain.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroUsuario(
        @NotNull(message = "Nome é obrigatório ")
        String nome,

        @NotNull(message = "Email é obrigatório")
        @Email(message = "Email deve seguir o formato meu@email.com")
        String email,

        @NotNull(message = "Senha é obrigatória ")
        String senha
) {
}

