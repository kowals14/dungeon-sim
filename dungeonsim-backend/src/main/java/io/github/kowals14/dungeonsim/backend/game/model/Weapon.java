package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.shared.enums.WeaponType;
import io.github.kowals14.dungeonsim.backend.game.utility.Dice;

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

    public Weapon() {
        this.name = "Sword";
        this.hitDie = new Dice(20);
        this.dmgDie = new Dice(6);
        this.type = WeaponType.MELEE;
        this.range = 1;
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
