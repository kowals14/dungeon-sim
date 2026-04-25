package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;

import java.util.UUID;

public class NonPlayableCharacter extends Character {
    public NonPlayableCharacter(
            UUID uuid,
            String name,
            CharacterBase characterBase,
            Weapon weapon,
            CharacterStatus status
    ) {
        super(
                uuid,
                name,
                characterBase,
                CharacterType.NPC,
                weapon,
                status
        );
    }
}
