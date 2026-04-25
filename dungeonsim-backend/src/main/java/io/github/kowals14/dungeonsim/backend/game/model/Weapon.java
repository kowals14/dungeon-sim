package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.utility.Dice;
import io.github.kowals14.dungeonsim.shared.enums.WeaponType;

/**
 * @param name TODO: Later add a UUID
 */
public record Weapon(
        String name,
        Dice hitDie,
        Dice dmgDie,
        WeaponType type,
        int range
) {

    public Weapon(
            String name,
            int hitDieSides,
            int dmgDieSides,
            WeaponType type,
            int range
    ) {
        this(
                name,
                new Dice(hitDieSides),
                new Dice(dmgDieSides),
                type,
                range
        );
    }

    @Override
    public String toString() {
        return name + " ([" + type + "] Range: " + range + " tile(s) HitDie: d" +
               hitDie.getSides() +
               " DamageDie: d" + dmgDie.getSides() + ")";
    }
}
