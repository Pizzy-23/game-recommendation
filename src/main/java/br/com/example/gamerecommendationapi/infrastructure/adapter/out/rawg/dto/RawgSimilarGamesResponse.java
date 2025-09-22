package br.com.example.gamerecommendationapi.infrastructure.adapter.out.rawg.dto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)
public record RawgSimilarGamesResponse(List<RawgGameResponse> results) {}
