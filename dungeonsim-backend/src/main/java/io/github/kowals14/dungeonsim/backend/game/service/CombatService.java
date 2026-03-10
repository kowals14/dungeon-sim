package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.backend.game.model.Weapon;
import io.github.kowals14.dungeonsim.backend.game.utility.Dice;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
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
            int damage = actor.getWeapon().getDmgDie().roll();
            target.applyDamage(damage);
            System.out.println(actor.getName() + " hit " + target.getName() + " for " + damage + " damage. " +
                    target.getName() + " has " + target.getStats().getHealth() + " HP remaining.");
        } else {
            System.out.println(actor.getName() + " missed " + target.getName() + ".");
        }
    }

    public boolean inRange(Weapon weapon, Vector2D src, Vector2D dst) {
        int dx = Math.abs(dst.getX() - src.getX());
        int dy = Math.abs(dst.getY() - src.getY());
        return Math.max(dx, dy) <= weapon.getRange();
    }

    public void statusCheck(Character character) {
        if(character.getStats().getHealth() <= 0 && character.getStatus() == CharacterStatus.ALIVE) {
            character.setStatus(CharacterStatus.DEAD);
            System.out.println(character + " is now dead.");
        }
        else if(character.getStats().getHealth() > 0 && character.getStatus() == CharacterStatus.DEAD) {
                character.setStatus(CharacterStatus.ALIVE);
                System.out.println(character + " has been revived.");
        }
    }
}

