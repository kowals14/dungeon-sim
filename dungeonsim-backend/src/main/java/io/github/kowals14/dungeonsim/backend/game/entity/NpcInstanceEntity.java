package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.model.CharacterBase;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("NPC")
public class NpcInstanceEntity extends CharacterInstanceEntity {
    public NpcInstanceEntity(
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

    public NpcInstanceEntity() {}

    @Override
    public CharacterType getType() { return CharacterType.NPC; }
}
