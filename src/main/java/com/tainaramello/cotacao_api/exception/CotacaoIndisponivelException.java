package com.tainaramello.cotacao_api.exception;

public class CotacaoIndisponivelException extends RuntimeException {

    public CotacaoIndisponivelException(Throwable causa){
        super("Serviço indisponível no momento. Tente novamente mais tarde.", causa);
    }
}
