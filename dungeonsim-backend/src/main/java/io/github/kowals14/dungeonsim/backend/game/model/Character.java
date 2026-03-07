package io.github.kowals14.dungeonsim.backend.game.model;

import java.util.UUID;

public class Character {
    private UUID characterId;
    private String name;
    private int health;

    public Character(String name) {
        this.characterId = UUID.randomUUID();
        this.name = name;
        this.health = 5;
    }

    public UUID getCharacterId() {
        return characterId;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void applyDamage(int amount) {
        health -= amount;
    }
}