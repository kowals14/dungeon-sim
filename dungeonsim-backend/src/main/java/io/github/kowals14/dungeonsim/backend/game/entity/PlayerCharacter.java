package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.model.CharacterBase;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterTier;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue ("PC")
public class PlayerCharacter extends Character {
    public PlayerCharacter(
            String name,
            CharacterBase characterBase,
            Weapon weapon,
            CharacterStatus status,
            CharacterTier tier
    ) {
        super(
                name,
                characterBase,
                weapon,
                status,
                tier
        );
    }

    public PlayerCharacter() { }

    @Override
    public CharacterType getType() {
        return CharacterType.PC;
    }
}
