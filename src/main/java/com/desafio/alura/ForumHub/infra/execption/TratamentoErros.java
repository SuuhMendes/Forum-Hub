package com.desafio.alura.ForumHub.infra.execption;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TratamentoErros {
    @ExceptionHandler(ValidacaoExcecao.class)
    public ResponseEntity tratarErroPersonalizado(ValidacaoExcecao ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
    @ExceptionHandler(CredenciaisInvalidas.class)
    public ResponseEntity<String> handleCredenciaisInvalidas(CredenciaisInvalidas ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ex.getMessage());
    }

}
