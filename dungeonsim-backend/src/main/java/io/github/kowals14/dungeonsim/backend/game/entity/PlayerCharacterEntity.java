package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.model.StatBlock;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.UUID;

@Entity
@DiscriminatorValue("PC")
public class PlayerCharacterEntity extends CharacterEntity {
    public PlayerCharacterEntity(
            UUID uuid,
            String name,
            StatBlock statBlock,
            WeaponEntity weapon,
            CharacterStatus status
    ) {
        super(uuid, name, statBlock, CharacterType.PC, weapon, status);
    }

    public PlayerCharacterEntity(
            String name,
            StatBlock statBlock,
            WeaponEntity weapon,
            CharacterStatus status
    ) {
        super(name, statBlock, CharacterType.PC, weapon, status);
    }

    public PlayerCharacterEntity() {}
}
