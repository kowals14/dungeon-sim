package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.model.CharacterBase;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("PC")
public class PlayerCharacterInstanceEntity extends CharacterInstanceEntity {
    public PlayerCharacterInstanceEntity(
            String name,
            CharacterBase characterBase,
            WeaponEntity weapon,
            CharacterStatus status
    ) {
        super(
                name,
                characterBase,
                weapon,
                status
        );
    }

    public PlayerCharacterInstanceEntity() {}

    @Override
    public CharacterType getType() { return CharacterType.PC; }
}
