package br.com.example.gamerecommendationapi.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.util.Set;

@Getter @Setter @AllArgsConstructor
public class Game {
    private Long id;
    private String title;
    private Set<Style> styles;
    private SystemRequirements minRequirements;
    private SystemRequirements recRequirements;
}
