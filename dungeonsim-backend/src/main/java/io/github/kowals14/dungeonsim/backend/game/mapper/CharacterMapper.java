package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.entity.CharacterInstanceEntity;
import io.github.kowals14.dungeonsim.backend.game.entity.CharacterTemplateEntity;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.NonPlayableCharacter;
import io.github.kowals14.dungeonsim.backend.game.model.PlayerCharacter;
import io.github.kowals14.dungeonsim.shared.dto.CharacterDTO;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;
import org.springframework.stereotype.Component;

@Component
public class CharacterMapper {
    private final WeaponMapper weaponMapper;

    public CharacterMapper(WeaponMapper weaponMapper) {
        this.weaponMapper = weaponMapper;
    }

    public CharacterDTO toCharacterDTO(Character character) {
        return new CharacterDTO(
                character.getUuid(),
                character.getName(),
                character.getBase()
                         .getAttributes()
                         .getHealth()
        );
    }

    public Character toCharacterModel(CharacterInstanceEntity characterInstanceEntity) {
        if (characterInstanceEntity.getType() == CharacterType.PC) {
            return new PlayerCharacter(
                    characterInstanceEntity.getUuid(),
                    characterInstanceEntity.getName(),
                    characterInstanceEntity.getCharacterBase(),
                    weaponMapper.toWeaponModel(characterInstanceEntity.getWeaponEntity()),
                    characterInstanceEntity.getStatus()
            );
        } else {
            return new NonPlayableCharacter(
                    characterInstanceEntity.getUuid(),
                    characterInstanceEntity.getName(),
                    characterInstanceEntity.getCharacterBase(),
                    weaponMapper.toWeaponModel(characterInstanceEntity.getWeaponEntity()),
                    characterInstanceEntity.getStatus()
            );
        }
    }
}
