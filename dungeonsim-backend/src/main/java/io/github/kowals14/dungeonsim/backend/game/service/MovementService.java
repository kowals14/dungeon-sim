package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.Character;
import io.github.kowals14.dungeonsim.backend.game.entity.Room;
import io.github.kowals14.dungeonsim.backend.game.enums.MovementResult;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.backend.game.utility.GridUtils;
import io.github.kowals14.dungeonsim.backend.game.enums.TileType;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
import org.springframework.stereotype.Service;

@Service
public class MovementService {
    private final GridUtils gridUtils = new GridUtils();

    public MovementResult move(
            Room room,
            Character actor,
            Vector2D<Integer> targetPosition
    ) {
        Tile targetTile = room.getTile(targetPosition);
        Tile actorTile = room.getTile(room.getRoomPopulation()
                                          .getPosition(actor.getUuid()));
        Vector2D<Integer> actorPosition = room.getRoomPopulation()
                                              .getPosition(actor.getUuid());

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
            room.getRoomPopulation()
                .setPosition(actor.getUuid(), targetPosition);
            System.out.println(
                    "Moved " + actor + " from " + actorPosition + " to " + targetPosition + ".");
        }

        return result;
    }

    private MovementResult validateMove(
            Room room,
            Character actor,
            Vector2D<Integer> actorPosition,
            Tile targetTile,
            Vector2D<Integer> targetPosition
    ) {
        if (targetTile.getType()
                      .equals(TileType.EMPTY)) {
            if (!gridUtils.checkObstacles(room, actorPosition, targetPosition)) {
                if (actor.getBase()
                         .getAttributes()
                         .getSpeed() >= targetPosition.distance(actorPosition)) {
                    return MovementResult.SUCCESS;
                } else {
                    System.out.println("Cannot move " + actor + " from " + actorPosition + " to " +
                                       targetPosition + ", it's too far away (Character speed: " +
                                       actor.getBase()
                                            .getAttributes()
                                            .getSpeed() + ", Distance: " +
                                       targetPosition.distance(actorPosition) + ").");
                    return MovementResult.TOO_FAR;
                }
            } else {
                System.out.println("Cannot move " + actor + " from " + actorPosition + " to " +
                                   targetPosition + " due to obstacle.");
                return MovementResult.OBSTACLE_BLOCKING_PATH;
            }
        } else {
            System.out.println(
                    "Cannot move " + actor + " from " + actorPosition + " to " + targetPosition +
                    " due to invalid target of type " + targetTile.getType()
                                                                  .toString());
            return MovementResult.INVALID_TARGET;
        }
    }
}
