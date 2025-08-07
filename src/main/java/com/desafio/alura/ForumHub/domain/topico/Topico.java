package com.desafio.alura.ForumHub.domain.topico;

import com.desafio.alura.ForumHub.domain.curso.Curso;
import com.desafio.alura.ForumHub.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Table(name = "topico")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    private String titulo;

    private String mensagem;

    @Column(name = "data_criacao")
    private LocalDateTime dataCriacao = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private EstadoTopico status = EstadoTopico.NAO_RESPONDIDO;

    @ManyToOne
    @JoinColumn(name = "autor")
    private Usuario autor;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "nome", column = @Column(name = "curso_nome"))
    })
    private Curso curso;

    public Topico(DadosTopico dadosTopico, Usuario autor) {
        this.titulo = dadosTopico.titulo();
        this.mensagem = dadosTopico.mensagem();
        this.curso = new Curso(dadosTopico.nomeCurso());
        this.autor = autor;
        this.dataCriacao = LocalDateTime.now();
        this.status = EstadoTopico.NAO_RESPONDIDO;
    }

    public void atualizarTopico(AtualizacaoTopico topicoAtualizado) {
        this.titulo = topicoAtualizado.titulo();
        this.mensagem = topicoAtualizado.mensagem();

    }

}

