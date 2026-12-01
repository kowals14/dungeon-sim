package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.model.CharacterBase;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterTier;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue ("NPC")
public class NonPlayableCharacter extends Character {
    public NonPlayableCharacter(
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

    public NonPlayableCharacter() { }

    @Override
    public CharacterType getType() {
        return CharacterType.NPC;
    }
}
