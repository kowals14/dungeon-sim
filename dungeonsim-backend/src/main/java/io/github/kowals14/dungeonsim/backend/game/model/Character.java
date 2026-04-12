package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.backend.game.utility.Dice;
import org.hibernate.resource.jdbc.internal.AbstractLogicalConnectionImplementor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Character {
    private UUID characterId;
    private String name;
    private StatBlock stats;


    private Weapon weapon;


    private CharacterStatus status;

    public Character(String name) {
        this.characterId = UUID.randomUUID();
        this.name = name;
        this.stats = new StatBlock(5, 5, 5, 5);
        this.weapon = new Weapon();
        this.status = CharacterStatus.ALIVE;
    }

    public Character(String name, UUID uuid) {
        this.characterId = uuid;
        this.name = name;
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

    @Override
    public String toString() {
        return name + " (characterId: " + characterId + ")";
    }
}
