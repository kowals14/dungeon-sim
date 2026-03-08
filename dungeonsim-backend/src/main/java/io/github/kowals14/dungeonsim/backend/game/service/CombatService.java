package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.utility.Dice;
import org.springframework.stereotype.Service;
import io.github.kowals14.dungeonsim.backend.game.model.Character;

@Service
public class CombatService {
    private Dice D20 = new Dice(20);

    public void attack(Character actor, Character target) {
        int hitRoll = actor.getWeapon().getHitDie().roll();
        int defRoll = D20.roll();
        int attackTotal = actor.getStats().getStrength() + hitRoll;
        int defenseTotal = target.getStats().getDefense() + defRoll;

        System.out.println(actor + " rolled " +
                hitRoll + " + " + actor.getStats().getStrength() + " STR = " + attackTotal + ".");
        System.out.println(target + " rolled " +
                defRoll + " + " + target.getStats().getDefense() + " DEF = " + defenseTotal + ".");

        if (attackTotal > defenseTotal) {
            //TODO: Death checks
            int damage = actor.getWeapon().getDmgDie().roll();
            target.applyDamage(damage);
            System.out.println(actor.getName() + " hit " + target.getName() + " for " + damage + " damage. " +
                    target.getName() + " has " + target.getStats().getHealth() + " HP remaining.");
        } else {
            System.out.println(actor.getName() + " missed " + target.getName() + ".");
        }
    }

    //TODO: evaluate attack range

}

