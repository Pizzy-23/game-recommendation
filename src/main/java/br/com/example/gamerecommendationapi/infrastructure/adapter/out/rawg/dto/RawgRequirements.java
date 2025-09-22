package br.com.example.gamerecommendationapi.infrastructure.adapter.out.rawg.dto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
@JsonIgnoreProperties(ignoreUnknown = true)
public record RawgRequirements(String minimum, String recommended) {}
