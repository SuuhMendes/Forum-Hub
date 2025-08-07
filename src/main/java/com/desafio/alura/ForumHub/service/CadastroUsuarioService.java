package com.desafio.alura.ForumHub.service;


import com.desafio.alura.ForumHub.domain.usuario.DadosAutenticacao;
import com.desafio.alura.ForumHub.domain.usuario.DadosCadastroUsuario;
import com.desafio.alura.ForumHub.domain.usuario.Usuario;
import com.desafio.alura.ForumHub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
    public class CadastroUsuarioService {

        @Autowired
        private UsuarioRepository repository;

        @Autowired
        private PasswordEncoder encoder;

        public Usuario cadastrar( DadosCadastroUsuario dados) {

                if (repository.findByLogin(dados.email()) != null){
                    throw new IllegalArgumentException("Login já cadastrado");}

                String senhaCriptografada = encoder.encode(dados.senha());
            Usuario usuario = new Usuario(dados.nome(),dados.email(),senhaCriptografada);


                return repository.save(usuario);
        }
    }


