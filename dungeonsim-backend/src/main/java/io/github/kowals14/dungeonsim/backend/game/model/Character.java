package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;

import java.util.UUID;

public class Character {
    private final UUID characterId;
    private final String name;
    private StatBlock stats;
    private final CharacterType type;
    private Weapon weapon;
    private CharacterStatus status;

    public Character(String name, CharacterType type) {
        this.type = type;
        this.characterId = UUID.randomUUID();
        this.name = name;
        this.stats = new StatBlock(5, 5, 5, 5);
        this.weapon = new Weapon();
        this.status = CharacterStatus.ALIVE;
    }

    public Character(String name, UUID uuid, CharacterType type) {
        this.characterId = uuid;
        this.name = name;
        this.type = type;
        this.stats = new StatBlock(5, 5, 5, 5);
        this.weapon = new Weapon();
        this.status = CharacterStatus.ALIVE;
    }

    public UUID getCharacterId() {
        return characterId;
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
        return name + " (characterId: " + characterId + ")";
    }
}
