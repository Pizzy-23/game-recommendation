package br.com.example.gamerecommendationapi.application.port.in;

import br.com.example.gamerecommendationapi.application.dto.GameResponse;
import br.com.example.gamerecommendationapi.application.dto.RecommendationRequest;
import java.util.List;

public interface GetGameRecommendationsUseCase {
    List<GameResponse> getRecommendations(RecommendationRequest request);
}
