package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.entity.Player;
import io.github.kowals14.dungeonsim.shared.dto.PlayerDTO;
import org.springframework.stereotype.Component;

@Component
public class PlayerMapper {
    private final CharacterMapper characterMapper;

    public PlayerMapper(CharacterMapper characterMapper) {
        this.characterMapper = characterMapper;
    }

    public PlayerDTO toPlayerDTO(Player player) {
        return new PlayerDTO(
                player.getUuid(),
                characterMapper.toCharacterDTO(player.getCharacter())
        );
    }
}
