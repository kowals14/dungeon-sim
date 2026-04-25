package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.MovementResult;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.backend.game.utility.GridUtils;
import io.github.kowals14.dungeonsim.shared.enums.TileType;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;
import org.springframework.stereotype.Service;

@Service
public class MovementService {
    private final GridUtils gridUtils = new GridUtils();

    public MovementResult move(
            Room room,
            Character actor,
            Vector2D targetPosition
    ) {
        Tile targetTile = room.getTile(targetPosition);
        Tile actorTile = room.getTile(room.getCharacterPosition(actor));
        Vector2D actorPosition = room.getCharacterPosition(actor);

        MovementResult result = validateMove(
                room,
                actor,
                actorPosition,
                targetTile,
                targetPosition
        );

        if (result.equals(MovementResult.SUCCESS)) {
            actorTile.setCharacter(null);
            targetTile.setCharacter(actor.getUuid());
            room.setCharacterPosition(actor, targetPosition);
            System.out.println("Moved " + actor + " from " + actorPosition +
                               " to " + targetPosition + ".");
        }

        return result;
    }

    private MovementResult validateMove(
            Room room,
            Character actor,
            Vector2D actorPosition,
            Tile targetTile,
            Vector2D targetPosition
    ) {
        if (targetTile.getType()
                      .equals(TileType.EMPTY)) {
            if (!gridUtils.checkObstacles(room, actorPosition, targetPosition)) {
                if (actor.getBase()
                         .getAttributes()
                         .getSpeed() >= targetPosition.distance(actorPosition)) {
                    return MovementResult.SUCCESS;
                } else {
                    System.out.println("Cannot move " + actor + " from " + actorPosition +
                                       " to " + targetPosition +
                                       ", it's too far away (Character speed: " +
                                       actor.getBase()
                                            .getAttributes()
                                            .getSpeed() + ", Distance: " + targetPosition.distance(
                            actorPosition) +
                                       ").");
                    return MovementResult.TOO_FAR;
                }
            } else {
                System.out.println("Cannot move " + actor + " from " + actorPosition +
                                   " to " + targetPosition + " due to obstacle.");
                return MovementResult.OBSTACLE_BLOCKING_PATH;
            }
        } else {
            System.out.println("Cannot move " + actor + " from " + actorPosition +
                               " to " + targetPosition + " due to invalid target of type " +
                               targetTile.getType()
                                         .toString());
            return MovementResult.INVALID_TARGET;
        }
    }
}
