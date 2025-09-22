package br.com.example.gamerecommendationapi.infrastructure.adapter.out.rawg;
import br.com.example.gamerecommendationapi.application.port.out.GameDataProviderPort;
import br.com.example.gamerecommendationapi.domain.model.Game;
import br.com.example.gamerecommendationapi.infrastructure.adapter.out.rawg.dto.RawgGameResponse;
import br.com.example.gamerecommendationapi.infrastructure.adapter.out.rawg.dto.RawgSimilarGamesResponse;
import br.com.example.gamerecommendationapi.infrastructure.adapter.out.rawg.mapper.RawgMapper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Component
public class RawgApiAdapter implements GameDataProviderPort {
    private final RestTemplate restTemplate;
    private final RawgMapper mapper;
    @Value("${rawg.api.key}")
    private String apiKey;
    private final String API_BASE_URL = "https://api.rawg.io/api";
    public RawgApiAdapter(RestTemplate restTemplate, RawgMapper mapper) {
        this.restTemplate = restTemplate;
        this.mapper = mapper;
    }
    @Override
    public Optional<Game> getGameDetailsById(Long gameId) {
        String url = API_BASE_URL + "/games/" + gameId + "?key=" + apiKey;
        try {
            RawgGameResponse response = restTemplate.getForObject(url, RawgGameResponse.class);
            return Optional.ofNullable(response).map(mapper::toDomain);
        } catch (Exception e) {
            System.err.println("Erro ao buscar detalhes do jogo com ID " + gameId + ": " + e.getMessage());
            return Optional.empty();
        }
    }
    @Override
    public List<Game> findGamesByGenres(String genreSlugs, int pageSize) {
        String url = API_BASE_URL + "/games?key=" + apiKey + "&genres=" + genreSlugs + "&page_size=" + pageSize;
        try {
            RawgSimilarGamesResponse response = restTemplate.getForObject(url, RawgSimilarGamesResponse.class);
            if (response == null || response.results() == null) return Collections.emptyList();
            return response.results().stream()
                    .map(RawgGameResponse::id)
                    .map(this::getGameDetailsById)
                    .filter(Optional::isPresent).map(Optional::get)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Erro ao buscar jogos pelos gêneros " + genreSlugs + ": " + e.getMessage());
            return Collections.emptyList();
        }
    }
    @Override
    public Optional<Game> findGameByName(String name) {
        String encodedName = URLEncoder.encode(name, StandardCharsets.UTF_8);
        String url = API_BASE_URL + "/games?key=" + apiKey + "&search=" + encodedName;
        
        try {
            RawgSimilarGamesResponse response = restTemplate.getForObject(url, RawgSimilarGamesResponse.class);

            if (response != null && response.results() != null && !response.results().isEmpty()) {
                // CORREÇÃO: Trocado getFirst() por get(0)
                return Optional.of(mapper.toDomain(response.results().get(0)));
            }
        } catch (Exception e) {
            System.err.println("Erro ao buscar jogo pelo nome '" + name + "': " + e.getMessage());
        }

        return Optional.empty();
    }

}
