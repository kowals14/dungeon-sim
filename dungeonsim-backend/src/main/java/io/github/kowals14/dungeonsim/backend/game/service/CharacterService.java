package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.TileType;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.Player;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
import org.springframework.stereotype.Service;


@Service
public class CharacterService {
    private final CombatService combatService;
    private final MovementService movementService;

    public CharacterService(CombatService combatService, MovementService movementService) {
        this.combatService = combatService;
        this.movementService = movementService;
    }

    public void commandCharacter(
            Room room,
            Character actor,
            Vector2D targetPosition,
            String command
    ) {
        switch (command) {
            case "attack":
                combatService.attack(room, actor, targetPosition);
                break;
            case "move":
                movementService.move(room, actor, targetPosition);
                break;
            default:
        }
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
            tile.setCharacter(character);
            System.out.println("Spawned " + player);
        }
    }

    public void spawnCharacter(
            Room room,
            int targetX,
            int targetY
    ) {
        Tile tile = room.getTile(targetX, targetY);
        Character character = new Character("NPC" + room.getCharacterCount());

        if (tile.getType().equals(TileType.EMPTY)) {
            room.addCharacter(character);
            room.setCharacterPosition(character.getCharacterId(), new Vector2D(targetX, targetY));
            tile.setCharacter(character);
            System.out.println("Spawned " + character);
        }
    }
}