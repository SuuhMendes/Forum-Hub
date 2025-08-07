package com.desafio.alura.ForumHub.controller.topico;

import com.desafio.alura.ForumHub.domain.topico.AtualizacaoTopico;
import com.desafio.alura.ForumHub.domain.topico.DadosTopico;
import com.desafio.alura.ForumHub.domain.topico.DetalhamentoTopico;
import com.desafio.alura.ForumHub.domain.usuario.Usuario;
import com.desafio.alura.ForumHub.service.TopicoService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    TopicoService service;

    @PostMapping
    public ResponseEntity<DetalhamentoTopico> cadastrar(@RequestBody @Valid DadosTopico dadosTopico, @AuthenticationPrincipal Usuario usuarioLogado) {
        var topico = service.cadastrarTopico(dadosTopico, usuarioLogado);
        return ResponseEntity.ok(new DetalhamentoTopico(topico));
    }

    @GetMapping
    public ResponseEntity<List<DetalhamentoTopico>> listagemTopicos() {
        var topicos = service.listarTopicos();
        return ResponseEntity.ok(topicos);
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<DetalhamentoTopico>> filtrarTopicos(
            @RequestParam String curso,
            @RequestParam Integer ano,
            @PageableDefault(size = 10, sort = "dataCriacao") Pageable paginacao) {

        Page<DetalhamentoTopico> page = service.listarPorCursoEAno(curso, ano, paginacao);
        return ResponseEntity.ok(page.getContent());
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<DetalhamentoTopico> atualizarTopico(
            @PathVariable Long id,
            @RequestBody @Valid AtualizacaoTopico atualizacaoTopico, @AuthenticationPrincipal Usuario usuario) {

        var topicoAtualizado = service.atualizarTopico(id, atualizacaoTopico, usuario);
        return ResponseEntity.ok(topicoAtualizado);
    }

    @DeleteMapping("deletar/{id}")
    @Transactional
    public ResponseEntity deletarTopico(@PathVariable Long id, @AuthenticationPrincipal Usuario usuario) {
        service.deletarTopico(id, usuario);
        return ResponseEntity.noContent().build();
    }


}



