package br.com.example.gamerecommendationapi.infrastructure.configuration;

import br.com.example.gamerecommendationapi.application.mapper.GameMapper;
import br.com.example.gamerecommendationapi.application.port.in.GetGameRecommendationsUseCase;
import br.com.example.gamerecommendationapi.application.port.out.GameDataProviderPort;
import br.com.example.gamerecommendationapi.application.service.RecommendationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class BeanConfiguration {

    @Bean
    public GetGameRecommendationsUseCase recommendationService(
            GameDataProviderPort gameDataProvider,
            GameMapper gameMapper
    ) {
        return new RecommendationService(gameDataProvider, gameMapper);
    }

    @Bean
    public GameMapper gameMapper() {
        return new GameMapper();
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
