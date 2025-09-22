package br.com.example.gamerecommendationapi.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record SystemRequirementsDto(
    @Schema(description = "Modelo da placa de vídeo do usuário", example = "NVIDIA GTX 1060")
    String videoCard,

    @Schema(description = "Modelo do processador do usuário", example = "Intel Core i5-7400")
    String processor,

    @Schema(description = "Quantidade de memória RAM em Gigabytes (GB)", example = "16")
    Integer memoryInGB,

    @Schema(description = "Sistema Operacional do usuário", example = "Windows 10")
    String so
) {}