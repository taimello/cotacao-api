package com.tainaramello.cotacao_api.exception;

import java.time.LocalDateTime;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import com.tainaramello.cotacao_api.dto.ErroResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestControllerAdvice
public class GlobalExceptionHandler {

    public static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MoedaNaoEncontradaException.class)
    public ResponseEntity<ErroResponse> tratarMoedaNaoEncontradaException(MoedaNaoEncontradaException e) {
        ErroResponse erro = new ErroResponse(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ErroResponse> tratarErrodeValidacao(HandlerMethodValidationException e) {
        ErroResponse erro = new ErroResponse(
                HttpStatus.BAD_REQUEST.value(),
                e.getAllErrors().get(0).getDefaultMessage(),
                LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    @ExceptionHandler(CotacaoIndisponivelException.class)
    public ResponseEntity<ErroResponse> tratarCotacaoIndisponivelException(CotacaoIndisponivelException e) {
        log.error("API não está respondendo", e);
        ErroResponse erro = new ErroResponse(
                HttpStatus.SERVICE_UNAVAILABLE.value(),
                e.getMessage(),
                LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(erro);
    }
}
