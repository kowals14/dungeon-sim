package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.utility.Dice;

import java.util.UUID;

public class Character {
    private UUID characterId;
    private String name;
    private int health;
    private int defense;
    private int strength;
    private int speed;
    private Weapon weapon;

    public Character(String name) {
        this.characterId = UUID.randomUUID();
        this.name = name;
        this.health = 5;
        this.defense = 5;
        this.strength = 5;
        this.speed = 5;
        this.weapon = new Weapon();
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

    public int getStrength() {
        return strength;
    }

    public int getDefense() {
        return defense;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public int getSpeed() {
        return speed;
    }
}