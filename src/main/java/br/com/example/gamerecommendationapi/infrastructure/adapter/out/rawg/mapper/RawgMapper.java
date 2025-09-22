package br.com.example.gamerecommendationapi.infrastructure.adapter.out.rawg.mapper;
import br.com.example.gamerecommendationapi.domain.model.Game;
import br.com.example.gamerecommendationapi.domain.model.Style;
import br.com.example.gamerecommendationapi.domain.model.SystemRequirements;
import br.com.example.gamerecommendationapi.infrastructure.adapter.out.rawg.dto.RawgGameResponse;
import br.com.example.gamerecommendationapi.infrastructure.adapter.out.rawg.dto.RawgGenre;
import org.springframework.stereotype.Component;
import java.util.Collections;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Component
public class RawgMapper {
    private static final long PC_PLATFORM_ID = 4L;
    public Game toDomain(RawgGameResponse dto) {
        if (dto == null) return null;
        SystemRequirements minRequirements = dto.platforms().stream().filter(p -> p.platform() != null && p.platform().id() == PC_PLATFORM_ID && p.requirements() != null && p.requirements().minimum() != null).findFirst().map(p -> parseRequirements(p.requirements().minimum())).orElse(null);
        Set<Style> styles = dto.genres() != null ? dto.genres().stream().map(this::toDomainStyle).collect(Collectors.toSet()) : Collections.emptySet();
        return new Game(dto.id(), dto.name(), styles, minRequirements, null);
    }
    private Style toDomainStyle(RawgGenre genreDto) {
        if (genreDto == null) return null;
        return new Style(genreDto.id().longValue(), genreDto.slug());
    }
    private SystemRequirements parseRequirements(String requirementsText) {
        if (requirementsText == null || requirementsText.isBlank()) return null;
        Integer memory = extractMemory(requirementsText);
        return new SystemRequirements(null, null, memory, null);
    }
    private Integer extractMemory(String text) {
        Pattern pattern = Pattern.compile("(\\d+)\\s*(GB|MB)", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            int value = Integer.parseInt(matcher.group(1));
            String unit = matcher.group(2).toUpperCase();
            if ("MB".equals(unit)) return (int) Math.ceil(value / 1024.0);
            return value;
        }
        return 0;
    }
}
