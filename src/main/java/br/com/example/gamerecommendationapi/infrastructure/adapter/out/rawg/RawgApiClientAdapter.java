package br.com.example.gamerecommendationapi.infrastructure.adapter.out.rawg;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component // Usaremos @Component aqui porque ele é uma implementação concreta de infra.
public class RawgApiClientAdapter {

    private final RestTemplate restTemplate;

    @Value("${rawg.api.key}") // Puxa a chave do application.properties
    private String apiKey;

    private final String RAWG_API_URL = "https://api.rawg.io/api";

    public RawgApiClientAdapter(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void buscarJogoPorNome(String nomeJogo) {
        String url = RAWG_API_URL + "/games?key=" + apiKey + "&search=" + nomeJogo;

        // Aqui você faria a chamada e mapearia a resposta para seu DTO
        // Ex: RawgGameSearchResponseDto response = restTemplate.getForObject(url, RawgGameSearchResponseDto.class);
        System.out.println("Chamando URL: " + url);
    }
}