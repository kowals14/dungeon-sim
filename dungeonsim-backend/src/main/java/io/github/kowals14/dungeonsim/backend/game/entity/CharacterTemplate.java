package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.enums.CharacterDifficulty;
import io.github.kowals14.dungeonsim.backend.game.model.CharacterBase;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table (name = "character_template")
public class CharacterTemplate {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    private UUID uuid;

    private String name;

    @Embedded
    private CharacterBase characterBase;

    @ManyToOne (cascade = CascadeType.DETACH, fetch = FetchType.EAGER)
    @JoinColumn (name = "weapon_name", referencedColumnName = "weapon_name")
    private Weapon weapon;

    @Enumerated (EnumType.STRING)
    private CharacterDifficulty difficulty;

    public CharacterTemplate(
            String name,
            CharacterBase characterBase,
            Weapon weapon,
            CharacterDifficulty difficulty
    ) {
        this.name = name;
        this.characterBase = characterBase;
        this.weapon = weapon;
        this.difficulty = difficulty;
    }

    public CharacterTemplate() { }

    public Weapon getWeaponEntity() { return weapon; }

    public UUID getUuid() { return uuid; }

    public CharacterBase getCharacterBase() { return characterBase; }

    public String getName() { return name; }

    public CharacterDifficulty getDifficulty() { return difficulty; }
}