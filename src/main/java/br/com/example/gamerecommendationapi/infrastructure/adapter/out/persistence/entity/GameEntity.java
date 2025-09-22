package br.com.example.gamerecommendationapi.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.Set;

@Entity @Table(name = "game")
@Getter @Setter
public class GameEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "game_style", joinColumns = @JoinColumn(name = "game_id"), inverseJoinColumns = @JoinColumn(name = "style_id"))
    private Set<StyleEntity> styles;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "min_requirements_id", referencedColumnName = "id")
    private SystemRequirementsEntity minRequirements;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "rec_requirements_id", referencedColumnName = "id")
    private SystemRequirementsEntity recRequirements;
}
