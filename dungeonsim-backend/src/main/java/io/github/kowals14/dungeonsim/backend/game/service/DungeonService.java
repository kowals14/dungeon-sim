package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.CommandResult;
import io.github.kowals14.dungeonsim.backend.game.mapper.DungeonStateMapper;
import io.github.kowals14.dungeonsim.backend.game.model.*;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.shared.dto.DungeonStateDTO;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DungeonService {

    private final PlayerService playerService;
    private final CharacterService characterService;
    private final RoundService roundService;
    private final DungeonStateMapper dungeonStateMapper;
    private final SpawnerService spawnerService;
    private final Map<UUID, Dungeon> testDungeonMap;

    public DungeonService(
            PlayerService playerService,
            CharacterService characterService,
            RoundService roundService,
            DungeonStateMapper dungeonStateMapper,
            SpawnerService spawnerService
    ) {
        this.dungeonStateMapper = dungeonStateMapper;
        this.spawnerService = spawnerService;
        this.testDungeonMap = new HashMap<UUID, Dungeon>();
        this.playerService = playerService;
        this.characterService = characterService;
        this.roundService = roundService;
    }

    // TODO: CONNECT DUNGEON SERVICE TO REPO TO PULL FROM DB LATER, THIS IS ONLY FOR TESTING
    public void createDungeon(UUID playerId) {
        Dungeon dungeon = new Dungeon(UUID.fromString("bc707ff9-b358-42e8-9b33-e617c521f658"));
        testDungeonMap.put(dungeon.getUuid(), dungeon);

        Player player = playerService.getPlayer(playerId);
        dungeon.addPlayer(player);

        System.out.println("Added " + dungeon);

        spawnerService.populateRoom(dungeon.getCurrentRoom(), Arrays.asList(player.getCharacter()));
    }

    public void commandCharacter(
            UUID dungeonId,
            UUID actorId,
            String command,
            int targetX,
            int targetY
    ) {
        Room room = this.getDungeon(dungeonId)
                        .getCurrentRoom();
        Character actor = room.getCharacter(actorId);
        Vector2D<Integer> targetPosition = new Vector2D<Integer>(targetX, targetY);

        if (roundService.validateTurn(room.getRound(), actor)) {
            if (characterService.commandCharacter(room, actor, targetPosition, command)
                                .equals(CommandResult.COMMAND_FAILED)) {
                System.out.println("Command failed, retry.");
            } else {
                System.out.println("Command succeeded.");
                roundService.hasWinner(room);
                room.getRound()
                    .nextTurn();
            }
        }
    }

    public Dungeon getDungeon(UUID dungeonId) {
        return testDungeonMap.get(dungeonId);
    }

    public DungeonStateDTO getDungeonState(UUID dungeonId) {
        return dungeonStateMapper.toDungeonStateDTO(getDungeon(dungeonId));
    }
}
