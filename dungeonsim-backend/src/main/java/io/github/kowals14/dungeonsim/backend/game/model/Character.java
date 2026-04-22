package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;

import java.util.UUID;

public class Character {
    private final UUID uuid;
    private final String name;
    private StatBlock stats;
    private final CharacterType type;
    private Weapon weapon;
    private CharacterStatus status;

    public Character(UUID uuid, String name, StatBlock stats, CharacterType type, Weapon weapon, CharacterStatus status) {
        this.uuid = uuid;
        this.name = name;
        this.stats = stats;
        this.type = type;
        this.weapon = weapon;
        this.status = status;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getName() {
        return name;
    }

    public StatBlock getStats() { return stats; }

    public void applyDamage(int amount) {
        stats.setHealth(stats.getHealth() - amount);
    }

    public CharacterStatus getStatus() {
        return status;
    }

    public void setStatus(CharacterStatus status) {
        this.status = status;
    }

    public Weapon getWeapon() { return weapon; }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public CharacterType getType() {
        return type;
    }

    @Override
    public String toString() {
        return name + " (characterId: " + uuid + ")";
    }
}