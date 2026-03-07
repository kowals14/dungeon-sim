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
        int attackTotal = actor.getStrength() + hitRoll;
        int defenseTotal = target.getDefense() + defRoll;

        System.out.println(actor.getName() + " (characterId: " + actor.getCharacterId() + ") rolled " +
                hitRoll + " + " + actor.getStrength() + " STR = " + attackTotal + ".");
        System.out.println(target.getName() + " (characterId: " + target.getCharacterId() + ") rolled " +
                defRoll + " + " + target.getDefense() + " DEF = " + defenseTotal + ".");

        if (attackTotal > defenseTotal) {
            int damage = actor.getWeapon().getDmgDie().roll();
            target.applyDamage(damage);
            System.out.println(actor.getName() + " hit " + target.getName() + " (characterId: " +
                    target.getCharacterId() + ") for " + damage + " damage. " + target.getName() + " has " +
                    target.getHealth() + " HP remaining.");
        } else {
            System.out.println(actor.getName() + " missed " + target.getName() + " (characterId: " +
                    target.getCharacterId() + ").");
        }
    }

}

