package br.com.example.gamerecommendationapi.application.dto.rawg;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RawgRequirements(String minimum, String recommended) {}