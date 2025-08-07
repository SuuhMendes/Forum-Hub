package com.desafio.alura.ForumHub.domain.topico;

import jakarta.validation.constraints.NotBlank;

public record AtualizacaoTopico(

        @NotBlank
        String titulo,

        @NotBlank

        String mensagem


) {

}
