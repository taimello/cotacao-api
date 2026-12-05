package com.tainaramello.cotacao_api.client;

import java.util.Map;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import com.tainaramello.cotacao_api.exception.CotacaoIndisponivelException;
import com.tainaramello.cotacao_api.exception.MoedaNaoEncontradaException;

@Component
public class AwesomeApiClient {

    private static final String BASE_URL = "https://economia.awesomeapi.com.br";

    private final RestClient restClient;

    public AwesomeApiClient() {
        this.restClient = RestClient.create(BASE_URL);
    }

    public AwesomeApiCotacao buscarCotacao(String moeda) {

        // 1 montar par de moedas
        String par = moeda + "-BRL";

        try {
            // 2 chamar a AwesomeAPI e guardar a resposta (map)
            Map<String, AwesomeApiCotacao> resposta = restClient.get()
                    .uri("/json/last/{par}", par)
                    .retrieve()
                    .body(new ParameterizedTypeReference<Map<String, AwesomeApiCotacao>>() {
                    });

            // 3 montar a chave do map: ex "USDBRL"
            String chave = moeda + "BRL";

            // 4 buscar no map pela chave e devolver a cotação, caso não exista, lançar
            // exceção
            AwesomeApiCotacao cotacao = resposta.get(chave);
            if (cotacao == null) {
                throw new MoedaNaoEncontradaException(moeda);
            }
            return cotacao;
        } catch (HttpClientErrorException.NotFound e) {
            throw new MoedaNaoEncontradaException(moeda);
        } catch (HttpServerErrorException | ResourceAccessException e) {
            throw new CotacaoIndisponivelException(e);
        }
    }
}
