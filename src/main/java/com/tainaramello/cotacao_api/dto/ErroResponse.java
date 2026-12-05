package com.tainaramello.cotacao_api.dto;

import java.time.LocalDateTime;

public record ErroResponse(
                int status,
                String mensagem,
                LocalDateTime dataHora) {
}