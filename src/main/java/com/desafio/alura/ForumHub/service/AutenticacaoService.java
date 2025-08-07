package com.desafio.alura.ForumHub.service;

import ch.qos.logback.core.boolex.Matcher;
import com.desafio.alura.ForumHub.domain.usuario.Usuario;
import com.desafio.alura.ForumHub.infra.execption.CredenciaisInvalidas;
import com.desafio.alura.ForumHub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AutenticacaoService implements UserDetailsService {

    @Autowired
     private UsuarioRepository repository;
    @Autowired
     private PasswordEncoder passwordEncoder;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findBylogin(username);
    }
    public Usuario autenticarUsuario(String email, String senha) {
        Usuario usuario = repository.findByLogin(email);


        if (usuario == null || !passwordEncoder.matches(senha, usuario.getSenha())) {
            throw new CredenciaisInvalidas();
        }

        return usuario;
    }

    }

