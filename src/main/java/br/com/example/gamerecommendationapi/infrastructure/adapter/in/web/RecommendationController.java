package br.com.example.gamerecommendationapi.infrastructure.adapter.in.web;

import br.com.example.gamerecommendationapi.application.dto.GameResponse;
import br.com.example.gamerecommendationapi.application.dto.RecommendationRequest;
import br.com.example.gamerecommendationapi.application.port.in.GetGameRecommendationsUseCase; 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
@Tag(name = "Recomendações de Jogos", description = "Endpoint para obter recomendações de jogos")
public class RecommendationController {

    private final GetGameRecommendationsUseCase getGameRecommendationsUseCase;

    public RecommendationController(GetGameRecommendationsUseCase getGameRecommendationsUseCase) {
        this.getGameRecommendationsUseCase = getGameRecommendationsUseCase;
    }

    @Operation(
        summary = "Busca recomendações de jogos",
        description = "Recebe as especificações do sistema do usuário e suas preferências de jogos e estilos, e retorna uma lista de jogos compatíveis."
    )
    @PostMapping
    public ResponseEntity<List<GameResponse>> getRecommendations(@RequestBody RecommendationRequest request) {
        List<GameResponse> recommendations = getGameRecommendationsUseCase.getRecommendations(request);
        return ResponseEntity.ok(recommendations);
    }
}