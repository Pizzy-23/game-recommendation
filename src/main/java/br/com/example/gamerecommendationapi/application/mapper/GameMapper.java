package br.com.example.gamerecommendationapi.application.mapper;

import br.com.example.gamerecommendationapi.application.dto.GameResponse;
import br.com.example.gamerecommendationapi.application.dto.SystemRequirementsDto;
import br.com.example.gamerecommendationapi.domain.model.Game;
import br.com.example.gamerecommendationapi.domain.model.Style;
import br.com.example.gamerecommendationapi.domain.model.SystemRequirements;
import java.util.stream.Collectors;
import java.util.Collections;

public class GameMapper {

    public GameResponse toResponse(Game game) {
        if (game == null) return null;
        return new GameResponse(
            game.getId(),
            game.getTitle(),
            game.getStyles() != null ? game.getStyles().stream().map(Style::getName).collect(Collectors.toSet()) : Collections.emptySet(),
            toDto(game.getMinRequirements()),
            toDto(game.getRecRequirements())
        );
    }

    private SystemRequirementsDto toDto(SystemRequirements requirements) {
        if (requirements == null) return null;
        return new SystemRequirementsDto(
            requirements.getVideoCard(),
            requirements.getProcessor(),
            requirements.getMemoryInGB(),
            requirements.getSo()
        );
    }
}
