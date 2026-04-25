package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.enums.CharacterDifficulty;
import io.github.kowals14.dungeonsim.backend.game.model.CharacterBase;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table (name = "character_template")
public class CharacterTemplateEntity {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    private UUID templateId;

    private String name;

    @Embedded
    private CharacterBase characterBase;

    @ManyToOne (cascade = CascadeType.DETACH, fetch = FetchType.EAGER)
    @JoinColumn (name = "weapon_name", referencedColumnName = "weapon_name")
    private WeaponEntity weaponEntity;

    @Enumerated (EnumType.STRING)
    private CharacterDifficulty difficulty;

    public CharacterTemplateEntity(
            String name,
            CharacterBase characterBase,
            WeaponEntity weaponEntity,
            CharacterDifficulty difficulty
    ) {
        this.name = name;
        this.characterBase = characterBase;
        this.weaponEntity = weaponEntity;
        this.difficulty = difficulty;
    }

    public CharacterTemplateEntity() {}

    public WeaponEntity getWeaponEntity() { return weaponEntity; }

    public UUID getTemplateId() { return templateId; }

    public CharacterBase getCharacterBase() { return characterBase; }

    public String getName() { return name; }

    public CharacterDifficulty getDifficulty() { return difficulty; }
}