package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.MovementResult;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static junit.framework.Assert.*;

@SpringBootTest
public class MovementServiceTest
{
    @Autowired
    private MovementService movementService;

    @ParameterizedTest
    @CsvSource({
            "0, 0, 3, 3, OBSTACLE_BLOCKING_PATH",
            "0, 0, 3, 1, OBSTACLE_BLOCKING_PATH",
            "0, 0, 2, 3, SUCCESS"
    })
    public void testObstacle(int ax, int ay, int tx, int ty, MovementResult expected) {
        Character actor = new Character("Actor");

        Room room = new Room();
        room.addCharacter(actor);
        room.setCharacterPosition(actor.getCharacterId(), new Vector2D(ax, ay));

        assertEquals(expected, movementService.move(room, actor, new Vector2D(tx, ty)));
    }
}