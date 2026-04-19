package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.backend.game.enums.AttackResult;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Weapon;
import io.github.kowals14.dungeonsim.backend.game.utility.GridUtils;
import io.github.kowals14.dungeonsim.backend.game.utility.Dice;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;
import org.springframework.stereotype.Service;
import io.github.kowals14.dungeonsim.backend.game.model.Character;

@Service
public class CombatService {
    private final Dice D20 = new Dice(20);
    private final GridUtils gridUtils = new GridUtils();
    private final RoundService roundService;

    public CombatService(RoundService roundService) {
        this.roundService = roundService;
    }

    public AttackResult attack(
            Room room,
            Character actor,
            Vector2D targetPosition
    ) {
        AttackResult result = evaluateAttack(room, actor, targetPosition);
        if(result.equals(AttackResult.SUCCESS)) {
            Character target = room.getCharacter(targetPosition);

            assert(target != null);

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

            statusCheck(target, room);
        }

        return result;
    }

    private AttackResult evaluateAttack(
            Room room,
            Character actor,
            Vector2D targetPosition
    ) {
        Vector2D actorPositon = room.getCharacterPosition(actor);
        Character target = room.getCharacter(targetPosition);

        if (target != null) {
            if(target.getStatus() == CharacterStatus.ALIVE) {
                if (inRange(actor.getWeapon(), actorPositon, targetPosition)) {
                    if(!gridUtils.checkObstacles(room, actorPositon, targetPosition)) {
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
        else {
            System.out.println(actor + " cannot attack " + targetPosition + ", it's an invalid target.");
            return AttackResult.INVALID_TARGET;
        }
    }

    private boolean inRange(Weapon weapon, Vector2D src, Vector2D dst) {
        int dx = Math.abs(dst.getX() - src.getX());
        int dy = Math.abs(dst.getY() - src.getY());
        return Math.max(dx, dy) <= weapon.getRange();
    }

    private void statusCheck(Character character, Room room) {
        if(character.getStats().getHealth() <= 0 && character.getStatus() == CharacterStatus.ALIVE) {
            character.setStatus(CharacterStatus.DEAD);
            if(character.getType().equals(CharacterType.PC)) { room.setPlayerCount(room.getPlayerCount() - 1); }
            else { room.setNpcCount(room.getNpcCount() - 1); }
            System.out.println(character + " is now dead.");
        }
        else if(character.getStats().getHealth() > 0 && character.getStatus() == CharacterStatus.DEAD) {
                character.setStatus(CharacterStatus.ALIVE);
                if(character.getType().equals(CharacterType.PC)) { room.setPlayerCount(room.getPlayerCount() + 1); }
                else { room.setNpcCount(room.getNpcCount() + 1); }
                System.out.println(character + " has been revived.");
        }
    }
}

