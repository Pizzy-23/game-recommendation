package br.com.example.gamerecommendationapi.infrastructure.adapter.out.persistence.repository;

import br.com.example.gamerecommendationapi.infrastructure.adapter.out.persistence.entity.GameEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringGameRepository extends JpaRepository<GameEntity, Long> {
}
