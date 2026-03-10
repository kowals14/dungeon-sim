package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.backend.game.enums.TileType;
import io.github.kowals14.dungeonsim.backend.game.enums.WeaponType;
import io.github.kowals14.dungeonsim.backend.game.model.*;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.utility.Dice;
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
        player.getCharacter().setWeapon(
                new Weapon("Bow", new Dice(20), new Dice(6), WeaponType.RANGED, 2));
        testPlayerMap.put(player.getPlayerId(), player);
        System.out.println("Added " + player);

        spawnCharacter(dungeon.getDungeonId(), 0, 0);
        spawnPlayer(dungeon.getDungeonId(), player.getPlayerId(), 2, 0);
    }

    public void commandCharacter(
            UUID dungeonId,
            UUID actorId,
            String command,
            int targetX,
            int targetY
    ) {
        Room room = testDungeonMap.get(dungeonId).getCurrentRoom();

        Vector2D actorPosition  = room.getCharacterPosition(actorId);
        Vector2D targetPosition = new Vector2D(targetX, targetY);

        Tile targetTile = room.getTile(targetX, targetY);
        Tile actorTile  = room.getTile(actorPosition);

        Character actor = room.getCharacter(actorId);

        switch (command) {
            case "attack":
                if (targetTile.getType().equals(TileType.CHARACTER)) {
                    Character target = targetTile.getCharacter();
                    if(target.getStatus() == CharacterStatus.ALIVE) {
                        if (combatService.inRange(actor.getWeapon(), actorPosition, targetPosition)) {
                            combatService.attack(actor, target);
                            combatService.statusCheck(target);
                        }
                        else {
                            System.out.println(actor + " cannot attack " + target + ", " + targetPosition +
                                    " is outside of range for " + actor.getWeapon());
                        }
                    }
                    else {
                        System.out.println(actor + " cannot attack " + target + ", they are dead.");
                    }
                }
                else {
                    System.out.println(actor + " cannot attack " + targetPosition + ", there is no target.");
                }
                break;
            case "move":
                if (targetTile.getType().equals(TileType.EMPTY)) {
                    actorTile.setCharacter(null);
                    targetTile.setCharacter(actor);
                    room.setCharacterPosition(actorId, new Vector2D(targetX, targetY));
                    System.out.println("Moved " + actor + " from " + actorPosition +
                            " to " + targetPosition + ".");
                }
                else if (targetTile.getType().equals(TileType.OBSTACLE)) {
                    System.out.println("Cannot move " + actor + " from " + actorPosition +
                            " to " + targetPosition + " due to obstacle.");
                }
                else if (targetTile.getType().equals(TileType.CHARACTER)) {
                    System.out.println("Cannot move " + actor + " from " + actorPosition +
                            " to " + targetPosition + " due to another character.");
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