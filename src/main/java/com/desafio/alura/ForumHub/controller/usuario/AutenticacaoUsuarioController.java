package com.desafio.alura.ForumHub.controller.usuario;

import com.desafio.alura.ForumHub.domain.usuario.DadosAutenticacao;
import com.desafio.alura.ForumHub.domain.usuario.Usuario;
import com.desafio.alura.ForumHub.infra.execption.CredenciaisInvalidas;
import com.desafio.alura.ForumHub.infra.security.TokenService;
import com.desafio.alura.ForumHub.service.AutenticacaoService;
import com.desafio.alura.ForumHub.service.CadastroUsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacaoUsuarioController {

    @Autowired
    private AuthenticationManager manager;
    @Autowired
    private TokenService tokenService;

    @Autowired
    private CadastroUsuarioService service;
    @Autowired
    AutenticacaoService autenticacaoService;

    @PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosAutenticacao dados) {
        var autenticado = autenticacaoService.autenticarUsuario(dados.login(), dados.senha());
        if (autenticado == null) {
            throw new CredenciaisInvalidas();
        }
        var token = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
        var authentication = manager.authenticate(token);
        return ResponseEntity.ok(tokenService.gerarToken((Usuario) authentication.getPrincipal()));
    }


}

