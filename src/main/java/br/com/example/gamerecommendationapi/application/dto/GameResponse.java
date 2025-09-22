package br.com.example.gamerecommendationapi.application.dto;

import java.util.Set;

public record GameResponse(
    Long id,
    String title,
    Set<String> styles,
    SystemRequirementsDto minRequirements,
    SystemRequirementsDto recRequirements
) {}
