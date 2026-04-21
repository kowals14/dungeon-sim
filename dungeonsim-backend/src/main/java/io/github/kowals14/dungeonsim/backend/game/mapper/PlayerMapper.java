package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.entity.PlayerEntity;
import io.github.kowals14.dungeonsim.backend.game.model.Player;
import org.springframework.stereotype.Component;

@Component
public class PlayerMapper {
    private final CharacterMapper characterMapper;

    public PlayerMapper(CharacterMapper characterMapper) {
        this.characterMapper = characterMapper;
    }

    public PlayerEntity toPlayerEntity(Player player) {
        return new PlayerEntity(characterMapper.toPlayerCharacterEntity(player.getCharacter()));
    }
}
