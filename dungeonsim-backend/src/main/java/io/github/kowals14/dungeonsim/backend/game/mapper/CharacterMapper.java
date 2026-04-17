package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.shared.dto.CharacterDTO;
import org.springframework.stereotype.Component;

@Component
public class CharacterMapper {
    public CharacterDTO toCharacterDTO(Character character) {
        return new CharacterDTO(
                character.getCharacterId(),
                character.getName(),
                character.getStats().getHealth()
        );
    }
}
