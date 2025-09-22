package br.com.example.gamerecommendationapi.application.port.out;
import br.com.example.gamerecommendationapi.domain.model.Game;
import java.util.List;
import java.util.Optional;

public interface GameDataProviderPort {
    Optional<Game> findGameByName(String name);
    Optional<Game> getGameDetailsById(Long gameId);
    List<Game> findGamesByGenres(String genreSlugs, int pageSize);
}
