package br.com.example.gamerecommendationapi.application.dto.rawg;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RawgPlatformDetails(RawgPlatform platform, RawgRequirements requirements) {}