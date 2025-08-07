package com.desafio.alura.ForumHub.domain.topico;

import jakarta.validation.constraints.NotBlank;

public record DadosTopico(
        @NotBlank
        String titulo,

        @NotBlank
        String mensagem,

        @NotBlank
        String nomeCurso


) {
}


