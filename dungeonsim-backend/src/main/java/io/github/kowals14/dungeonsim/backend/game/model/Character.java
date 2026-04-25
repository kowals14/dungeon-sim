package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;

import java.util.UUID;

public abstract class Character {
    private final UUID uuid;
    private final String name;
    private final CharacterBase base;
    private final CharacterType type;
    private int currentHp;
    private Weapon weapon;
    private CharacterStatus status;

    public Character(
            UUID uuid,
            String name,
            CharacterBase base,
            CharacterType type,
            Weapon weapon,
            CharacterStatus status
    ) {
        this.uuid = uuid;
        this.name = name;
        this.base = base;
        this.type = type;
        this.currentHp = base.getAttributes()
                             .getHealth();
        this.weapon = weapon;
        this.status = status;
    }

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

    public CharacterType getType() { return type; }

    @Override
    public String toString() { return name + " (characterId: " + uuid + ")"; }
}