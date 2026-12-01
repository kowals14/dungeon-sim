package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.model.CharacterBase;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterTier;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterType;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Inheritance (strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn (name = "character_type")
@Table (name = "character")
public abstract class Character {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column (name = "character_id")
    private UUID uuid;

    private String name;

    @Embedded
    private CharacterBase base;

    private int currentHp;

    @ManyToOne (fetch = FetchType.EAGER)
    @JoinColumn (name = "weapon_name")
    private Weapon weapon;

    @Enumerated (EnumType.STRING)
    private CharacterStatus status;
    @Enumerated (EnumType.STRING)
    private CharacterTier tier;

    public Character(
            String name,
            CharacterBase base,
            Weapon weapon,
            CharacterStatus status,
            CharacterTier tier
    ) {
        this.name = name;
        this.base = base;
        this.currentHp = base.getAttributes()
                             .getHealth();
        this.weapon = weapon;
        this.status = status;
        this.tier = tier;
    }
    public Character() { }

    public CharacterTier getTier() { return tier; }

    public void setTier(CharacterTier tier) { this.tier = tier; }

    public UUID getUuid() { return uuid; }

    public String getName() { return name; }

    public CharacterBase getBase() { return base; }

    public int getCurrentHp() { return currentHp; }

    public void applyDamage(int amount) {
        currentHp = Math.max(0, currentHp - amount);
    }

    public CharacterStatus getStatus() { return status; }

    public void setStatus(CharacterStatus status) { this.status = status; }

    public Weapon getWeapon() { return weapon; }

    public void setWeapon(Weapon weapon) { this.weapon = weapon; }

    public abstract CharacterType getType();

    @Override
    public String toString() { return name + " (characterId: " + uuid + ")"; }

    public int getCurrentHP() {
        return currentHp;
    }
}