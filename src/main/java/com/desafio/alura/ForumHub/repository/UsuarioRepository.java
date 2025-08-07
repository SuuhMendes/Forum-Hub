package com.desafio.alura.ForumHub.repository;


import com.desafio.alura.ForumHub.domain.usuario.Usuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;


@Repository
public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
 Usuario findByNome(String s);

 UserDetails findBylogin(String username);

 Usuario findByLogin(String login);

}
