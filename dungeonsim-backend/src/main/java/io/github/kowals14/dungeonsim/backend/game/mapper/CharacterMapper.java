package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.entity.CharacterEntity;
import io.github.kowals14.dungeonsim.backend.game.entity.NpcEntity;
import io.github.kowals14.dungeonsim.backend.game.entity.PlayerCharacterEntity;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.shared.dto.CharacterDTO;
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
                character.getStats().getHealth()
        );
    }

    public CharacterEntity toCharacterEntity(Character character) {
        return new CharacterEntity(
                character.getUuid(),
                character.getName(),
                character.getStats(),
                character.getType(),
                weaponMapper.toWeaponEntity(character.getWeapon()),
                character.getStatus()
        );
    }

    public PlayerCharacterEntity toPlayerCharacterEntity(Character character) {
        return new PlayerCharacterEntity(
                character.getUuid(),
                character.getName(),
                character.getStats(),
                weaponMapper.toWeaponEntity(character.getWeapon()),
                character.getStatus()
        );
    }

    public NpcEntity toNpcEntity(Character character) {
        return new NpcEntity(
                character.getUuid(),
                character.getName(),
                character.getStats(),
                weaponMapper.toWeaponEntity(character.getWeapon()),
                character.getStatus()
        );
    }

    public Character toCharacterModel(CharacterEntity characterEntity) {
        return new Character(
                characterEntity.getUuid(),
                characterEntity.getName(),
                characterEntity.getStatBlock(),
                characterEntity.getType(),
                weaponMapper.toWeaponModel(characterEntity.getWeapon()),
                characterEntity.getStatus()
        );
    }
}
