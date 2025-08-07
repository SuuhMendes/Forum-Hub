package com.desafio.alura.ForumHub.controller.usuario;


import com.desafio.alura.ForumHub.domain.usuario.DadosAutenticacao;
import com.desafio.alura.ForumHub.domain.usuario.DadosCadastroUsuario;
import com.desafio.alura.ForumHub.domain.usuario.Usuario;
import com.desafio.alura.ForumHub.service.CadastroUsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cadastrar")
public class CadastroUsuarioController {

    @Autowired
    private CadastroUsuarioService service;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DadosCadastroUsuario dados) {
        Usuario usuario = service.cadastrar(dados);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}


