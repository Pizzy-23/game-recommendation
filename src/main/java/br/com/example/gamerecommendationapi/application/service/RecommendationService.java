package br.com.example.gamerecommendationapi.application.service;

import br.com.example.gamerecommendationapi.application.dto.GameResponse;
import br.com.example.gamerecommendationapi.application.dto.RecommendationRequest;
import br.com.example.gamerecommendationapi.application.dto.SystemRequirementsDto;
import br.com.example.gamerecommendationapi.application.mapper.GameMapper;
import br.com.example.gamerecommendationapi.application.port.in.GetGameRecommendationsUseCase;
import br.com.example.gamerecommendationapi.application.port.out.GameDataProviderPort;
import br.com.example.gamerecommendationapi.domain.model.Game;
import br.com.example.gamerecommendationapi.domain.model.Style;

import java.util.*;
import java.util.stream.Collectors;

public class RecommendationService implements GetGameRecommendationsUseCase {

    private final GameDataProviderPort gameDataProvider;
    private final GameMapper gameMapper;

    private static final int STYLES_QUOTA = 30;
    private static final int GAME_GENRES_QUOTA = 20;

    public RecommendationService(GameDataProviderPort gameDataProvider, GameMapper gameMapper) {
        this.gameDataProvider = gameDataProvider;
        this.gameMapper = gameMapper;
    }

    @Override
    public List<GameResponse> getRecommendations(RecommendationRequest request) {
        SystemRequirementsDto userSystem = request.userSystem();
        List<Game> gamesFromStyles = new ArrayList<>();
        List<Game> gamesFromGameGenres = new ArrayList<>();
        
        boolean hasStyles = request.styles() != null && !request.styles().isEmpty();
        boolean hasGames = request.games() != null && !request.games().isEmpty();

        // --- CORREÇÃO APLICADA AQUI: Declaramos a variável uma única vez ---
        // A variável agora é final e seu valor é determinado condicionalmente na inicialização.
        final Optional<Game> baseGameFromInputOpt = hasGames 
                ? gameDataProvider.findGameByName(request.games().get(0)) 
                : Optional.empty();

        // 1. PISTA 1: Busca baseada nos ESTILOS explícitos do usuário.
        if (hasStyles) {
            String styleSlugs = String.join(",", request.styles());
            System.out.println("Buscando " + STYLES_QUOTA + " jogos para os estilos do input: " + styleSlugs);
            gamesFromStyles = gameDataProvider.findGamesByGenres(styleSlugs, STYLES_QUOTA);
        }

        // 2. PISTA 2: Busca baseada nos GÊNEROS do JOGO que o usuário forneceu.
        if (baseGameFromInputOpt.isPresent()) {
            Game baseGame = baseGameFromInputOpt.get();
            String gameGenreSlugs = baseGame.getStyles().stream()
                    .map(Style::getName)
                    .limit(3)
                    .collect(Collectors.joining(","));

            if (!gameGenreSlugs.isBlank()) {
                int quotaForThisSearch = hasStyles ? GAME_GENRES_QUOTA : STYLES_QUOTA;
                System.out.println("Buscando " + quotaForThisSearch + " jogos baseados nos gêneros do jogo '" + baseGame.getTitle() + "': " + gameGenreSlugs);
                gamesFromGameGenres = gameDataProvider.findGamesByGenres(gameGenreSlugs, quotaForThisSearch);
            }
        } else if (hasGames) {
            // Log apenas se o usuário tentou buscar um jogo e ele não foi encontrado
             System.err.println("Jogo '" + request.games().get(0) + "' não foi encontrado.");
        }
        
        // 3. COMBINAÇÃO E FILTRAGEM
        Map<Long, Game> combinedGamesMap = new LinkedHashMap<>();
        gamesFromStyles.forEach(game -> combinedGamesMap.put(game.getId(), game));
        gamesFromGameGenres.forEach(game -> combinedGamesMap.putIfAbsent(game.getId(), game));

        List<Game> combinedGames = new ArrayList<>(combinedGamesMap.values());
        
        return combinedGames.stream()
                // A lógica do filtro continua a mesma e agora funciona, pois baseGameFromInputOpt é final.
                .filter(game -> baseGameFromInputOpt.isEmpty() || !game.getId().equals(baseGameFromInputOpt.get().getId()))
                .filter(game -> meetsMinimumRequirements(game, userSystem))
                .map(gameMapper::toResponse)
                .collect(Collectors.toList());
    }

    private boolean meetsMinimumRequirements(Game game, SystemRequirementsDto userSystem) {
        if (game.getMinRequirements() == null || game.getMinRequirements().getMemoryInGB() == null || game.getMinRequirements().getMemoryInGB() == 0) {
            return true;
        }
        if (userSystem == null || userSystem.memoryInGB() == null) {
            return false;
        }
        return userSystem.memoryInGB() >= game.getMinRequirements().getMemoryInGB();
    }
}