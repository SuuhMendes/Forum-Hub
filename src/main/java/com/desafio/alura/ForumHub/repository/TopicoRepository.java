package com.desafio.alura.ForumHub.repository;

import com.desafio.alura.ForumHub.domain.topico.Topico;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {
    Optional<Topico> findByTituloAndMensagem(@NotBlank String titulo, @NotBlank String mensagem);

    @Query("""
                SELECT t FROM Topico t
                WHERE LOWER(t.curso.nome) = LOWER(:curso)
                AND YEAR (t.dataCriacao) = :ano
                ORDER BY t.dataCriacao ASC
            """)
    Page<Topico> buscarPorCursoEAno(String curso, int ano, Pageable page);
}

