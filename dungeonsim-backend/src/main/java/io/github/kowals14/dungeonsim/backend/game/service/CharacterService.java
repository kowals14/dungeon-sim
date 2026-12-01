package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.Character;
import io.github.kowals14.dungeonsim.backend.game.entity.Dungeon;
import io.github.kowals14.dungeonsim.backend.game.entity.Room;
import io.github.kowals14.dungeonsim.backend.game.entity.Weapon;
import io.github.kowals14.dungeonsim.backend.game.enums.AttackResult;
import io.github.kowals14.dungeonsim.backend.game.enums.CommandResult;
import io.github.kowals14.dungeonsim.backend.game.enums.MovementResult;
import io.github.kowals14.dungeonsim.backend.game.model.RoomPopulation;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.backend.game.repository.CharacterRepository;
import io.github.kowals14.dungeonsim.backend.game.utility.GridUtils;
import io.github.kowals14.dungeonsim.backend.game.utility.MathHelper;
import io.github.kowals14.dungeonsim.backend.game.dto.ActionRequestDTO;
import io.github.kowals14.dungeonsim.backend.game.dto.AttackActionRequestDTO;
import io.github.kowals14.dungeonsim.backend.game.dto.MoveActionRequestDTO;
import io.github.kowals14.dungeonsim.backend.game.dto.PassActionRequestDTO;
import io.github.kowals14.dungeonsim.backend.game.enums.ActionType;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.backend.game.enums.TileType;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;


@Service
public class CharacterService {
    private final CombatService combatService;
    private final MovementService movementService;
    private final CharacterRepository characterRepository;
    private final GridUtils gridUtils = new GridUtils();

    public CharacterService(
            CombatService combatService,
            MovementService movementService,
            CharacterRepository characterRepository
    ) {
        this.combatService = combatService;
        this.movementService = movementService;
        this.characterRepository = characterRepository;
    }

    public CommandResult commandCharacter(
            Room room,
            Character actor,
            Vector2D<Integer> actorPosition,
            Vector2D<Integer> targetPosition,
            ActionType actionType
    ) {

        if(actor.getStatus() == CharacterStatus.DEAD) {
            System.out.println(actor.getName() + "cannot do anything, they are dead");
            return CommandResult.COMMAND_SUCCESS;
        }

        switch (actionType) {
            case ATTACK:
                Character target = room.getRoomPopulation()
                                       .getCharacter(room.getTile(targetPosition)
                                                         .getActorId());
                if (!combatService.attack(room, actor, target, actorPosition, targetPosition)
                                  .equals(AttackResult.SUCCESS)) {
                    return CommandResult.COMMAND_FAILED;
                }
                characterRepository.save(target);
                break;
            case MOVE:
                if (!movementService.move(room, actor, targetPosition)
                                    .equals(MovementResult.SUCCESS)) {
                    return CommandResult.COMMAND_FAILED;
                }
                break;
            case PASS:
                break;
            default:
                return CommandResult.COMMAND_FAILED;
        }

        characterRepository.save(actor);

        return CommandResult.COMMAND_SUCCESS;
    }

    public ActionRequestDTO getNPCAction(
            Dungeon dungeon,
            UUID actorId
    ) {
        ActionRequestDTO actionRequestDTO;
        boolean willAttack = false;

        Room room = dungeon.getRoom();
        RoomPopulation population = room.getRoomPopulation();
        UUID playerId = dungeon.getPlayer()
                               .getCharacter()
                               .getUuid();
        Vector2D<Integer> playerPosition = population.getPosition(playerId);
        Vector2D<Integer> actorPosition = population.getPosition(actorId);
        double distanceFromPlayer = actorPosition.distance(playerPosition);
        Weapon actorWeapon = population.getCharacter(actorId)
                                       .getWeapon();

        // adjacent offsets
        List<Vector2D<Integer>> adjacentOffsets = List.of(
                new Vector2D<>(0, -1),
                new Vector2D<>(0, 1),
                new Vector2D<>(-1, 0),
                new Vector2D<>(1, 0)
        );

        // within attack range — check adjacent tiles for player
        if (distanceFromPlayer <= 1.5) {
            for (Vector2D<Integer> offset : adjacentOffsets) {
                Vector2D<Integer> adjacent = new Vector2D<>(
                        MathHelper.clamp(actorPosition.getX() + offset.getX(), 0, room.getWidth() - 1),
                        MathHelper.clamp(actorPosition.getY() + offset.getY(), 0, room.getHeight() - 1)
                );
                if (adjacent.equals(playerPosition)) {
                    return new AttackActionRequestDTO(
                            actorId,
                            playerId,
                            actorPosition,
                            playerPosition
                    );
                }
            }
        }

        // within sight range — move toward player if no obstacles
        if (distanceFromPlayer <= actorWeapon.getRange() + 2 && !gridUtils.checkObstacles(
                room,
                actorPosition,
                playerPosition
        )) {
            Vector2D<Integer> bestMove = null;
            double bestDistance = distanceFromPlayer;

            for (Vector2D<Integer> offset : adjacentOffsets) {
                Vector2D<Integer> candidate = new Vector2D<>(
                        MathHelper.clamp(actorPosition.getX() + offset.getX(), 0, room.getWidth() - 1),
                        MathHelper.clamp(actorPosition.getY() + offset.getY(), 0, room.getHeight() - 1)
                );

                Tile tile = room.getTile(candidate);
                if (tile == null || !tile.getType()
                                         .equals(TileType.EMPTY)) continue;

                double dist = candidate.distance(playerPosition);
                if (dist < bestDistance) {
                    bestDistance = dist;
                    bestMove = candidate;
                }
            }

            if (bestMove != null) {
                return new MoveActionRequestDTO(actorId, actorPosition, bestMove);
            }

            // no valid move toward player — pass turn
            return new PassActionRequestDTO(actorId, actorPosition);
        }

        // out of range — move in random direction
        List<Vector2D<Integer>> validMoves = new ArrayList<>();
        for (Vector2D<Integer> offset : adjacentOffsets) {
            Vector2D<Integer> candidate = new Vector2D<>(
                    MathHelper.clamp(actorPosition.getX() + offset.getX(), 0, room.getWidth() - 1),
                    MathHelper.clamp(actorPosition.getY() + offset.getY(), 0, room.getHeight() - 1)
            );
            Tile tile = room.getTile(candidate);
            if (tile != null && tile.getType()
                                    .equals(TileType.EMPTY)) {
                validMoves.add(candidate);
            }
        }

        if (validMoves.isEmpty()) {
            return new PassActionRequestDTO(actorId, actorPosition);
        }

        Vector2D<Integer> randomMove = validMoves.get(new Random().nextInt(validMoves.size()));
        return new MoveActionRequestDTO(actorId, actorPosition, randomMove);
    }
}