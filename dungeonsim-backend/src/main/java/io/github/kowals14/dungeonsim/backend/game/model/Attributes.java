package io.github.kowals14.dungeonsim.backend.game.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class Attributes {
    private int health;
    private int strength;
    private int defense;
    private int speed;

    public Attributes() {
        this.health = 0;
        this.strength = 0;
        this.defense = 0;
        this.speed = 0;
    }

    public Attributes(
            int health,
            int strength,
            int defense,
            int speed
    ) {
        this.health = health;
        this.strength = strength;
        this.defense = defense;
        this.speed = speed;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    @Override
    public String toString() {
        return "HP: " + health + " STR: " + strength + " DEF: " + defense + " SPD: " + speed;
    }
}
