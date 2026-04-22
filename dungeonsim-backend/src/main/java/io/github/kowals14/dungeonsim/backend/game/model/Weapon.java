package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.shared.enums.WeaponType;
import io.github.kowals14.dungeonsim.backend.game.utility.Dice;

import java.util.UUID;

public class Weapon {
    //TODO: Later add a UUID
    private final String name;
    private final Dice hitDie;
    private final Dice dmgDie;
    private final WeaponType type;
    private final int range;

    public Weapon(String name, Dice hitDie, Dice dmgDie, WeaponType type, int range) {
        this.name = name;
        this.hitDie = hitDie;
        this.dmgDie = dmgDie;
        this.type = type;
        this.range = range;
    }

    public Weapon(String name, int hitDieSides, int dmgDieSides, WeaponType type, int range) {
        this.name = name;
        this.hitDie = new Dice(hitDieSides);
        this.dmgDie = new Dice(dmgDieSides);
        this.type = type;
        this.range = range;
    }

    public String getName() {
        return name;
    }

    public Dice getHitDie() {
        return hitDie;
    }

    public Dice getDmgDie() {
        return dmgDie;
    }

    public WeaponType getType() {
        return type;
    }

    public int getRange() {
        return range;
    }

    @Override
    public String toString() {
        return name + " ([" + type + "] Range: " + range + " tile(s) HitDie: d" + hitDie.getSides() +
                " DamageDie: d" + dmgDie.getSides() + ")";
    }
}
