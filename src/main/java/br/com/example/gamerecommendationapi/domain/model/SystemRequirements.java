package br.com.example.gamerecommendationapi.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor
public class SystemRequirements {
    private String videoCard;
    private String processor;
    private Integer memoryInGB;
    private String so;
}
