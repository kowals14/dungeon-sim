package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.model.StatBlock;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.UUID;

@Entity
@DiscriminatorValue("NPC")
public class NpcEntity extends CharacterEntity {
    public NpcEntity(UUID uuid, String name, StatBlock statBlock, CharacterType type, WeaponEntity weapon, CharacterStatus status) {
        super(uuid, name, statBlock, type, weapon, status);
    }
}
