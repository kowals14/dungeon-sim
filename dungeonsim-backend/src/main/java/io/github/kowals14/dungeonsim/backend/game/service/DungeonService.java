package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.Dungeon;
import io.github.kowals14.dungeonsim.backend.game.model.Player;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class DungeonService {

//    private DungeonRepository dungeonRepository;
    private Map<UUID, Dungeon> testDungeonMap;
    private PlayerService playerService;
    private CharacterService characterService;
    private RoundService roundService;

    public DungeonService(
            PlayerService playerService,
            CharacterService characterService,
            RoundService roundService
    ) {
        this.testDungeonMap = new HashMap<UUID, Dungeon>();;
        this.playerService = playerService;
        this.characterService = characterService;
        this.roundService = roundService;
    }

    // Currently no repo, just using map for now. Spawning logic is temporarily here just for testing
    public void createDungeon(UUID playerId) {
        Dungeon dungeon = new Dungeon();
        testDungeonMap.put(dungeon.getDungeonId(), dungeon);
        System.out.println("Added " + dungeon);

        Player player = playerService.getPlayer(playerId);

        characterService.spawnCharacter(dungeon.getCurrentRoom(), 0, 0);
        characterService.spawnPlayer(dungeon.getCurrentRoom(), playerService.getPlayer(playerId), 2, 0);
    }

    public void commandCharacter(
            UUID dungeonId,
            UUID actorId,
            String command,
            int targetX,
            int targetY
    ) {
        Room room = this.getDungeon(dungeonId).getCurrentRoom();
        Character actor = room.getCharacter(actorId);
        Vector2D targetPosition = new Vector2D(targetX, targetY);

        roundService.validateTurn(room);
        characterService.commandCharacter(room, actor, targetPosition, command);
    }

    public Dungeon getDungeon(UUID dungeonId) {
        return testDungeonMap.get(dungeonId);
    }


}
