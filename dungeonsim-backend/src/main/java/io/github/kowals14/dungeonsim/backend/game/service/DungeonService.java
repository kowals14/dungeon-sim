package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.CommandResult;
import io.github.kowals14.dungeonsim.backend.game.mapper.DungeonStateMapper;
import io.github.kowals14.dungeonsim.backend.game.mapper.WeaponMapper;
import io.github.kowals14.dungeonsim.backend.game.model.*;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.repository.WeaponRepository;
import io.github.kowals14.dungeonsim.shared.dto.DungeonStateDTO;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class DungeonService {

//    private DungeonRepository dungeonRepository;
    private Map<UUID, Dungeon> testDungeonMap;
    private final PlayerService playerService;
    private final CharacterService characterService;
    private final RoundService roundService;
    private final DungeonStateMapper dungeonStateMapper;
    private final WeaponMapper weaponMapper;
    private final WeaponRepository weaponRepository;

    public DungeonService(
            PlayerService playerService,
            CharacterService characterService,
            RoundService roundService, DungeonStateMapper dungeonStateMapper, WeaponMapper weaponMapper, WeaponRepository weaponRepository
    ) {
        this.dungeonStateMapper = dungeonStateMapper;
        this.weaponMapper = weaponMapper;
        this.weaponRepository = weaponRepository;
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

        Character npc = new Character(
                UUID.fromString("aad90bde-8b39-46ec-9708-62f900aed77b"),
                "NPC",
                new StatBlock(5,5,5,5),
                CharacterType.NPC,
                weaponMapper.toWeaponModel(weaponRepository.findById("Longsword").orElseThrow()),
                CharacterStatus.ALIVE
        );

        characterService.spawnCharacter(dungeon.getCurrentRoom(), npc,0, 0);
        characterService.spawnPlayer(dungeon.getCurrentRoom(), player, 2, 0);

        roundService.resetRound(dungeon.getCurrentRoom());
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

        if(roundService.validateTurn(room.getRound(), actor)) {
            if(characterService.commandCharacter(room, actor, targetPosition, command)
                            .equals(CommandResult.COMMAND_FAILED)) {
                System.out.println("Command failed, retry.");
            }
            else {
                System.out.println("Command succeeded.");
                roundService.hasWinner(room);
                room.getRound().nextTurn();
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
