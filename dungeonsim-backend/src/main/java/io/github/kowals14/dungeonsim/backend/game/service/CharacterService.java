package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.AttackResult;
import io.github.kowals14.dungeonsim.backend.game.enums.CommandResult;
import io.github.kowals14.dungeonsim.backend.game.enums.MovementResult;
import io.github.kowals14.dungeonsim.shared.enums.TileType;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.Player;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;
import org.springframework.stereotype.Service;


@Service
public class CharacterService {
    private final CombatService combatService;
    private final MovementService movementService;

    public CharacterService(CombatService combatService, MovementService movementService) {
        this.combatService = combatService;
        this.movementService = movementService;
    }

    public CommandResult commandCharacter(
            Room room,
            Character actor,
            Vector2D targetPosition,
            String command
    ) {
        switch (command) {
            case "attack":
                if(!combatService.attack(room, actor, targetPosition).equals(AttackResult.SUCCESS)) {
                    return CommandResult.COMMAND_FAILED;
                }
                break;
            case "move":
                if(!movementService.move(room, actor, targetPosition).equals(MovementResult.SUCCESS)) {
                    return CommandResult.COMMAND_FAILED;
                }
                break;
            default:
                return CommandResult.COMMAND_FAILED;
        }

        return CommandResult.COMMAND_SUCCESS;
    }

    public void spawnPlayer(
            Room room,
            Player player,
            int targetX,
            int targetY
    ) {
        Tile tile = room.getTile(targetX, targetY);
        Character character = player.getCharacter();

        if (tile.getType().equals(TileType.EMPTY)) {
            room.addCharacter(character);
            room.setCharacterPosition(character.getCharacterId(), new Vector2D(targetX, targetY));
            tile.setCharacter(character.getCharacterId());
            room.setPlayerCount(room.getPlayerCount() + 1);
            System.out.println("Spawned " + player);
        }
    }

    public void spawnCharacter(
            Room room,
            Character character,
            int targetX,
            int targetY
    ) {
        Tile tile = room.getTile(targetX, targetY);

        if (tile.getType().equals(TileType.EMPTY)) {
            room.addCharacter(character);
            room.setCharacterPosition(character.getCharacterId(), new Vector2D(targetX, targetY));
            tile.setCharacter(character.getCharacterId());
            room.setNpcCount(room.getNpcCount() + 1);
            System.out.println("Spawned " + character);
        }
    }
}