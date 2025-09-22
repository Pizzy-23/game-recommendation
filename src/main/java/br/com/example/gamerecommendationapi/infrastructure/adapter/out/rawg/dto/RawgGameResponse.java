package br.com.example.gamerecommendationapi.infrastructure.adapter.out.rawg.dto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)
public record RawgGameResponse(Long id, String name, List<RawgGenre> genres, List<RawgPlatformDetails> platforms) {}
