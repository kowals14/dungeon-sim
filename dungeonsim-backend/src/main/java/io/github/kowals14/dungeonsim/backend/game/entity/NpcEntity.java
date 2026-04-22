package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.model.StatBlock;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.util.UUID;

@Entity
@DiscriminatorValue("NPC")
public class NpcEntity extends CharacterEntity {
    public NpcEntity(
            UUID uuid,
            String name,
            StatBlock statBlock,
            WeaponEntity weapon,
            CharacterStatus status
    ) {
        super(uuid, name, statBlock, CharacterType.NPC, weapon, status);
    }

    public NpcEntity(
            String name,
            StatBlock statBlock,
            WeaponEntity weapon,
            CharacterStatus status
    ) {
        super(name, statBlock, CharacterType.NPC, weapon, status);
    }
}
