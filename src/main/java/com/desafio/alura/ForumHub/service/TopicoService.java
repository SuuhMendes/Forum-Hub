package com.desafio.alura.ForumHub.service;

import com.desafio.alura.ForumHub.domain.topico.AtualizacaoTopico;
import com.desafio.alura.ForumHub.domain.topico.DadosTopico;
import com.desafio.alura.ForumHub.domain.topico.DetalhamentoTopico;
import com.desafio.alura.ForumHub.domain.topico.Topico;
import com.desafio.alura.ForumHub.domain.usuario.Usuario;
import com.desafio.alura.ForumHub.infra.execption.ValidacaoExcecao;
import com.desafio.alura.ForumHub.repository.TopicoRepository;
import com.desafio.alura.ForumHub.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicoService {

    @Autowired
    TopicoRepository topicoRepository;
    @Autowired
    UsuarioRepository usuarioRepository;

    public Topico cadastrarTopico(@Valid DadosTopico dadosTopico, Usuario usuarioLogado) {

        boolean topicoExiste = topicoRepository
                .findByTituloAndMensagem(dadosTopico.titulo(), dadosTopico.mensagem())
                .isPresent();
        if (topicoExiste) {
            throw new IllegalArgumentException("Tópico duplicado: título e mensagem já existem.");
        }


        Topico topico = new Topico(dadosTopico, usuarioLogado);
        return topicoRepository.save(topico);

    }

    public List<DetalhamentoTopico> listarTopicos() {
        return topicoRepository.findAll().stream()
                .map(DetalhamentoTopico::new)
                .toList();
    }

    public Page<DetalhamentoTopico> listarPorCursoEAno(String curso, Integer ano, Pageable pageable) {
        Page<Topico> topicos = topicoRepository.buscarPorCursoEAno(curso, ano, pageable);
        if (topicos.isEmpty()) {
            throw new ValidacaoExcecao("Nao encontrdao");
        }
        return topicos.map(DetalhamentoTopico::new);
    }

    @Transactional
    public DetalhamentoTopico atualizarTopico(Long id, AtualizacaoTopico atualizacaoTopico, Usuario usuario) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico não encontrado com ID: " + id));

        verificarPermissao(topico, usuario);
        topico.atualizarTopico(atualizacaoTopico);

        return new DetalhamentoTopico(topico);

    }

    @Transactional
    public void deletarTopico(Long id, Usuario usuario) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ValidacaoExcecao("Tópico não encontrado"));
        verificarPermissao(topico, usuario);


        topicoRepository.delete(topico);
    }

    private void verificarPermissao(Topico topico, Usuario usuario) {
        if (!topico.getAutor().equals(usuario)) {
            throw new ValidacaoExcecao("Você não tem permissão para deletar ou atualizar este tópico, somente o usuario que criou.");
        }
    }


}







