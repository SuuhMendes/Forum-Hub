package com.desafio.alura.ForumHub.infra.security;

import com.desafio.alura.ForumHub.repository.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
public class SecurityFillter extends OncePerRequestFilter {
        @Autowired
        private TokenService tokenService;
        @Autowired
        UsuarioRepository usuarioRepository;

        @Override
        protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
            var tokenJwt = recuperarTokenJwt(request);
            if (tokenJwt != null) {

                var login = tokenService.obterDadosDoToken(tokenJwt);
                var usuario = usuarioRepository.findBylogin(login);

                var authentication = new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());

                SecurityContextHolder.getContext().setAuthentication(authentication);

            }


            filterChain.doFilter(request, response);

        }

        private String recuperarTokenJwt(HttpServletRequest request) {
            var authorization = request.getHeader("Authorization");

            if (authorization != null) {
                return authorization.replace("Bearer ", "");

            }
            return null;
        }
    }

