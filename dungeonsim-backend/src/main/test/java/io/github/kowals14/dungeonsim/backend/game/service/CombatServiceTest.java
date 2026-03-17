package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.AttackResult;
import io.github.kowals14.dungeonsim.backend.game.enums.WeaponType;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Weapon;
import io.github.kowals14.dungeonsim.backend.game.utility.Dice;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static junit.framework.Assert.*;

@SpringBootTest
public class CombatServiceTest
{
    @Autowired
    private CombatService combatService;

    @ParameterizedTest
    @CsvSource({
            "0, 0, 3, 3, OBSTACLE_BLOCKING_TARGET",
            "0, 0, 3, 1, OBSTACLE_BLOCKING_TARGET",
            "0, 0, 2, 3, SUCCESS"
    })
    public void testObstacle(int ax, int ay, int tx, int ty, AttackResult expected) {
        Character actor = new Character("Actor");
        Character target = new Character("Target");

        actor.setWeapon(new Weapon("Bow", new Dice(20), new Dice(6), WeaponType.RANGED, 5));

        Room room = new Room();
        room.addCharacter(actor);
        room.addCharacter(target);
        room.setCharacterPosition(actor.getCharacterId(), new Vector2D(ax, ay));
        room.setCharacterPosition(target.getCharacterId(), new Vector2D(tx, ty));

        assertEquals(expected, combatService.attack(room, actor, target));
    }
}
