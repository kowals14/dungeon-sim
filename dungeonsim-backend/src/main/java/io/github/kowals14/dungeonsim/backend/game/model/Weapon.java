package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.enums.WeaponType;
import io.github.kowals14.dungeonsim.backend.game.utility.Dice;

public class Weapon {
    private final String name;
    private final Dice hitDie;
    private final Dice dmgDie;
    private final WeaponType type;

    public Weapon(String name, Dice hitDie, Dice dmgDie, WeaponType type) {
        this.name = name;
        this.hitDie = hitDie;
        this.dmgDie = dmgDie;
        this.type = type;
    }

    public Weapon() {
        this.name = "Weapon";
        this.hitDie = new Dice(20);
        this.dmgDie = new Dice(6);
        this.type = WeaponType.MELEE;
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

    @Override
    public String toString() {
        return name + " [" + type + "] HitDie: d" + hitDie.getSides() + " DamageDie: d" + dmgDie.getSides();
    }
}
