package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.TileType;
import io.github.kowals14.dungeonsim.backend.game.model.*;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class CharacterService {
    private Map<UUID, Dungeon> testDungeonMap;
    private Map<UUID, Player> testPlayerMap;

    public CharacterService() {
        testPlayerMap   = new HashMap<UUID, Player>();
        testDungeonMap  = new HashMap<UUID, Dungeon>();

        Dungeon dungeon = new Dungeon();
        testDungeonMap.put(dungeon.getDungeonId(), dungeon);
        System.out.println("Added dungeon dungeonId:" + dungeon.getDungeonId());

        Player player = new Player();
        player.createCharacter("Player1");
        testPlayerMap.put(player.getPlayerId(), player);
        System.out.println("Added player playerId:" + player.getPlayerId() +
                " with character " + player.getCharacter().getName() +
                " characterId:" + player.getCharacter().getCharacterId());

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
        switch (command) {
            case "attack":
                if(tile.getType().equals(TileType.CHARACTER)) {
                    tile.getCharacter().applyDamage(2);
                    System.out.println("Applied 2 damage to character characterId:" + tile.getCharacter().getCharacterId() +
                            " they now have " + tile.getCharacter().getHealth() + " health.");
                }
                break;
            case "move":
                if(tile.getType().equals(TileType.EMPTY)) {
                    int[] characterPosition = room.getCharacterPosition(characterId);
                    Tile srcTile = room.getTile(characterPosition[0], characterPosition[1]);
                    srcTile.setCharacter(null);
                    tile.setCharacter(room.getCharacter(characterId));
                    room.setCharacterPosition(characterId, new int[] {targetX, targetY});
                    System.out.println("Moved character characterId:" + characterId + " from {" + characterPosition[0] +
                            ", " + characterPosition[1] + "} to {" + targetX + ", " + targetY + "}.");
                }
                else if(tile.getType().equals(TileType.OBSTACLE)) {
                    int[] characterPosition = room.getCharacterPosition(characterId);
                    System.out.println("Cannot move character characterId:" + characterId +
                            " from {" + characterPosition[0] + ", " + characterPosition[1] +
                            "} to {" + targetX + ", " + targetY + "} due to obstacle.");
                }
                else if(tile.getType().equals(TileType.CHARACTER)) {
                    int[] characterPosition = room.getCharacterPosition(characterId);
                    System.out.println("Cannot move character characterId:" + characterId +
                            " from {" + characterPosition[0] + ", " + characterPosition[1] +
                            "} to {" + targetX + ", " + targetY + "} due to another character.");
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
            room.setCharacterPosition(character.getCharacterId(), new int[] {targetX, targetY});
            tile.setCharacter(character);
            System.out.println("Spawned player's playerId:" + player.getPlayerId() + " character " + character.getName() +
                    " characterId:" + character.getCharacterId());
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
            room.setCharacterPosition(character.getCharacterId(), new int[] {targetX, targetY});
            tile.setCharacter(character);
            System.out.println("Spawned character " + character.getName() +
                    " characterId:" + character.getCharacterId());
        }
    }
}
