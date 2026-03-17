package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.backend.game.enums.AttackResult;
import io.github.kowals14.dungeonsim.backend.game.enums.TileType;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.backend.game.model.Weapon;
import io.github.kowals14.dungeonsim.backend.game.utility.Dice;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
import org.springframework.stereotype.Service;
import io.github.kowals14.dungeonsim.backend.game.model.Character;

@Service
public class CombatService {
    private final Dice D20 = new Dice(20);

    public AttackResult attack(
            Room room,
            Character actor,
            Character target
    ) {
        AttackResult result = evaluateAttack(room, actor, target);
        if(result.equals(AttackResult.SUCCESS)) {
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

            statusCheck(target);
        }

        return result;
    }

    private AttackResult evaluateAttack(
            Room room,
            Character actor,
            Character target
    ) {
        Vector2D actorPositon = room.getCharacterPosition(actor);
        Vector2D targetPosition = room.getCharacterPosition(target);

        if(target.getStatus() == CharacterStatus.ALIVE) {
            if (inRange(actor.getWeapon(), actorPositon, targetPosition)) {
                if(!checkObstacles(room, actorPositon, targetPosition)) {
                    return AttackResult.SUCCESS;
                }
                else {
                    System.out.println(actor + " cannot attack " + target + ", " + targetPosition +
                            " is blocked by an obstacle.");
                    return AttackResult.OBSTACLE_BLOCKING_TARGET;
                }
            }
            else {
                System.out.println(actor + " cannot attack " + target + ", " + targetPosition +
                        " is outside of range for " + actor.getWeapon());
                return AttackResult.OUT_OF_RANGE;
            }
        }
        else {
            System.out.println(actor + " cannot attack " + target + ", they are dead.");
            return AttackResult.TARGET_DEAD;
        }
    }

    private boolean inRange(Weapon weapon, Vector2D src, Vector2D dst) {
        int dx = Math.abs(dst.getX() - src.getX());
        int dy = Math.abs(dst.getY() - src.getY());
        return Math.max(dx, dy) <= weapon.getRange();
    }

    private void statusCheck(Character character) {
        if(character.getStats().getHealth() <= 0 && character.getStatus() == CharacterStatus.ALIVE) {
            character.setStatus(CharacterStatus.DEAD);
            System.out.println(character + " is now dead.");
        }
        else if(character.getStats().getHealth() > 0 && character.getStatus() == CharacterStatus.DEAD) {
                character.setStatus(CharacterStatus.ALIVE);
                System.out.println(character + " has been revived.");
        }
    }

    // Bresenham's line algorithm
    private boolean checkObstacles(Room room, Vector2D src, Vector2D dst) {
        int x0 = src.getX(), y0 = src.getY();
        int x1 = dst.getX(), y1 = dst.getY();

        int dx = Math.abs(x1 - x0);
        int dy = Math.abs(y1 - y0);
        int sx = x0 < x1 ? 1 : -1;
        int sy = y0 < y1 ? 1 : -1;
        int err = dx - dy;

        while(true) {
            if (x0 == x1 && y0 == y1) break;

            Tile tile = room.getTile(x0, y0);
            if (tile.getType().equals(TileType.OBSTACLE)) return true;

            int e2 = 2 * err;
            if (e2 > -dy) { err -= dy; x0 += sx; }
            if (e2 <  dx) { err += dx; y0 += sy; }
        }

        return false;
    }
}

