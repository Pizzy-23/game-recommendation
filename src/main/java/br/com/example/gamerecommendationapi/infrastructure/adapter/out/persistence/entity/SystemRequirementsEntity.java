package br.com.example.gamerecommendationapi.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity @Table(name = "system_requirements")
@Getter @Setter
public class SystemRequirementsEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String videoCard;
    private String processor;
    
    @Column(name = "memory_in_gb") 
    private Integer memoryInGB; 
    
    private String so;
}