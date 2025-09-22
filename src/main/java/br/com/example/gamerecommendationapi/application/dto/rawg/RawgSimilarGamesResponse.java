package br.com.example.gamerecommendationapi.application.dto.rawg;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RawgSimilarGamesResponse(List<RawgGameResponse> results) {}