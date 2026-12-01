package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.entity.Character;
import io.github.kowals14.dungeonsim.backend.game.dto.CharacterDTO;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
import org.springframework.stereotype.Component;

@Component
public class CharacterMapper {
    private final WeaponMapper weaponMapper;

    public CharacterMapper(WeaponMapper weaponMapper) {
        this.weaponMapper = weaponMapper;
    }

    public CharacterDTO toCharacterDTO(Character character, Vector2D<Integer> coordinates) {
        return new CharacterDTO(
                character.getUuid(),
                character.getName(),
                character.getBase()
                         .getAttributes()
                         .getHealth(),
                character.getTier(),
                coordinates
        );
    }

}
