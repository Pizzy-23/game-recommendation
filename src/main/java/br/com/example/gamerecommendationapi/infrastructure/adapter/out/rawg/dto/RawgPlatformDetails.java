package br.com.example.gamerecommendationapi.infrastructure.adapter.out.rawg.dto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
@JsonIgnoreProperties(ignoreUnknown = true)
public record RawgPlatformDetails(RawgPlatform platform, RawgRequirements requirements) {}
