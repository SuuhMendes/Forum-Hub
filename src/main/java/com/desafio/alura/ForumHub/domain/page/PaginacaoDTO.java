package com.desafio.alura.ForumHub.domain.page;

import org.springframework.data.domain.Page;

import java.util.List;
public record PaginacaoDTO<T>(List<T> conteudo,
                                  int paginas,
                                  int totalPaginas,
                                  long totalElementos) {
        public PaginacaoDTO(Page<T> page){
            this(page.getContent(), page.getNumber(), page.getTotalPages(), page.getTotalElements());
        }
    }


