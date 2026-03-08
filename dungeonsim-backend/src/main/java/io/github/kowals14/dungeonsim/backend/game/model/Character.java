package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.utility.Dice;

import java.util.UUID;

public class Character {
    private UUID characterId;
    private String name;
    private StatBlock stats;
    private Weapon weapon;

    public Character(String name) {
        this.characterId = UUID.randomUUID();
        this.name = name;
        this.stats = new StatBlock(5, 5, 5, 5);
        this.weapon = new Weapon();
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

    public Weapon getWeapon() { return weapon; }

    @Override
    public String toString() {
        return name + " (characterId: " + characterId + ")";
    }
}