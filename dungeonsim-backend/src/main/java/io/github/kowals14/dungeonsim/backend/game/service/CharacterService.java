package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.TileType;
import io.github.kowals14.dungeonsim.backend.game.model.*;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class CharacterService {
    private final CombatService combatService;
    private Map<UUID, Dungeon> testDungeonMap;
    private Map<UUID, Player> testPlayerMap;

    public CharacterService(CombatService combatService) {
        this.combatService = combatService;
        testPlayerMap  = new HashMap<UUID, Player>();
        testDungeonMap = new HashMap<UUID, Dungeon>();

        Dungeon dungeon = new Dungeon();
        testDungeonMap.put(dungeon.getDungeonId(), dungeon);
        System.out.println("Added " + dungeon);

        Player player = new Player();
        player.createCharacter("Bob");
        testPlayerMap.put(player.getPlayerId(), player);
        System.out.println("Added " + player);

        spawnCharacter(dungeon.getDungeonId(), 0, 0);
        spawnPlayer(dungeon.getDungeonId(), player.getPlayerId(), 2, 0);
    }

    public void commandCharacter(
            UUID dungeonId,
            UUID characterId,
            String command,
            int targetX,
            int targetY
    ) {
        Room room = testDungeonMap.get(dungeonId).getCurrentRoom();
        Tile tile = room.getTile(targetX, targetY);
        Character actor = room.getCharacter(characterId);

        switch (command) {
            case "attack":
                if (tile.getType().equals(TileType.CHARACTER)) {
                    Character target = tile.getCharacter();
                    combatService.attack(actor, target);
                }
                break;
            case "move":
                Vector2D srcPosition = room.getCharacterPosition(characterId);
                if (tile.getType().equals(TileType.EMPTY)) {
                    Tile srcTile = room.getTile(srcPosition);
                    srcTile.setCharacter(null);
                    tile.setCharacter(actor);
                    room.setCharacterPosition(characterId, new Vector2D(targetX, targetY));
                    System.out.println("Moved " + actor + " from " + srcPosition +
                            " to {" + targetX + ", " + targetY + "}.");
                }
                else if (tile.getType().equals(TileType.OBSTACLE)) {
                    System.out.println("Cannot move " + actor + " from " + srcPosition +
                            " to {" + targetX + ", " + targetY + "} due to obstacle.");
                }
                else if (tile.getType().equals(TileType.CHARACTER)) {
                    System.out.println("Cannot move " + actor + " from " + srcPosition +
                            " to {" + targetX + ", " + targetY + "} due to another character.");
                }
                break;
            default:
        }
    }

    public void spawnPlayer(
            UUID dungeonId,
            UUID playerId,
            int targetX,
            int targetY
    ) {
        Room room = testDungeonMap.get(dungeonId).getCurrentRoom();
        Tile tile = room.getTile(targetX, targetY);
        Player player = testPlayerMap.get(playerId);
        Character character = player.getCharacter();

        if (tile.getType().equals(TileType.EMPTY)) {
            room.addCharacter(character);
            room.setCharacterPosition(character.getCharacterId(), new Vector2D(targetX, targetY));
            tile.setCharacter(character);
            System.out.println("Spawned " + player);
        }
    }

    public void spawnCharacter(
            UUID dungeonId,
            int targetX,
            int targetY
    ) {
        Dungeon dungeon = testDungeonMap.get(dungeonId);
        Room room = dungeon.getCurrentRoom();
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