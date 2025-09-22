package br.com.example.gamerecommendationapi.application.dto;

import java.util.List;

public record RecommendationRequest(
    SystemRequirementsDto userSystem,
    List<String> games,
    List<String> styles
) {}
