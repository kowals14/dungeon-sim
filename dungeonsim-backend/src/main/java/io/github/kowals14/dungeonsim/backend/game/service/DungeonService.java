package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.*;
import io.github.kowals14.dungeonsim.backend.game.entity.Character;
import io.github.kowals14.dungeonsim.backend.game.enums.*;
import io.github.kowals14.dungeonsim.backend.game.mapper.DungeonStateMapper;
import io.github.kowals14.dungeonsim.backend.game.model.Attributes;
import io.github.kowals14.dungeonsim.backend.game.model.CharacterBase;
import io.github.kowals14.dungeonsim.backend.game.repository.DungeonRepository;
import io.github.kowals14.dungeonsim.shared.dto.DungeonStateDTO;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterTier;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
public class DungeonService {

    private final PlayerService playerService;
    private final CharacterService characterService;
    private final RoundService roundService;
    private final DungeonStateMapper dungeonStateMapper;
    private final DungeonRepository dungeonRepository;
    private final SpawnerService spawnerService;
    private final RoomService roomService;

    public DungeonService(
            PlayerService playerService,
            CharacterService characterService,
            RoundService roundService,
            DungeonStateMapper dungeonStateMapper,
            DungeonRepository dungeonRepository,
            SpawnerService spawnerService,
            RoomService roomService
    ) {
        this.dungeonStateMapper = dungeonStateMapper;
        this.dungeonRepository = dungeonRepository;
        this.spawnerService = spawnerService;
        this.playerService = playerService;
        this.characterService = characterService;
        this.roundService = roundService;
        this.roomService = roomService;
    }

    public DungeonStateDTO testGeneration(DungeonTier dungeonTier) {
        List<RoomTier> roomTiers = new ArrayList<>();

        for (int i = 0; i < dungeonTier.getRandomRoomCount(new Random()); i++) {
            roomTiers.add(dungeonTier.getRandomRoomTier(new Random()));
        }

        Dungeon dungeon = new Dungeon(
                dungeonTier, roomTiers, new Player(new PlayerCharacter(
                "test",
                new CharacterBase(new Attributes(5, 5, 5, 5), Species.GNOME, CharacterClass.CLERIC),
                new Weapon(),
                CharacterStatus.ALIVE,
                CharacterTier.PLAYER
        )), new Room(), new Round()
        );

        roomService.generateRoom(dungeon);
        spawnerService.spawnCharacters(dungeon);

        return dungeonStateMapper.toDungeonStateDTO(dungeon);
    }

    public UUID createDungeon(
            UUID playerId,
            DungeonTier dungeonTier
    ) {
        Player player = playerService.getPlayer(playerId);

        List<RoomTier> roomTiers = new ArrayList<>();

        for (int i = 0; i < dungeonTier.getRandomRoomCount(new Random()); i++) {
            roomTiers.add(dungeonTier.getRandomRoomTier(new Random()));
        }

        Dungeon dungeon = new Dungeon(dungeonTier, roomTiers, player, new Room(), new Round());

        roomService.generateRoom(dungeon);
        spawnerService.spawnCharacters(dungeon);
        dungeonRepository.save(dungeon);

        return dungeon.getUuid();
    }

    public void commandCharacter(
            UUID dungeonId,
            UUID actorId,
            String command,
            int targetX,
            int targetY
    ) {
        Dungeon dungeon = getDungeon(dungeonId);

        Room room = dungeon.getRoom();
        Round round = dungeon.getRound();

        Character actor = room.getRoomPopulation()
                              .getCharacter(actorId);

        Vector2D<Integer> targetPosition = new Vector2D<>(targetX, targetY);

        if (roundService.validateTurn(round, actor)) {
            if (characterService.commandCharacter(room, actor, targetPosition, command)
                                .equals(CommandResult.COMMAND_FAILED)) {
                System.out.println("Command failed, retry.");
            } else {
                System.out.println("Command succeeded.");
                switch (roundService.hasWinner(room, round)) {
                    case ROOM_NOT_CLEARED -> round.nextTurn();
                    case ROOM_CLEARED -> roomCleared();
                    case PLAYERS_DEAD -> playersDead();
                }
                dungeonRepository.save(dungeon);
            }
        }
    }

    public void roomCleared() { }

    public void playersDead() { }

    public Dungeon getDungeon(UUID dungeonId) {
        Dungeon dungeon = dungeonRepository.findById(dungeonId)
                                           .orElseThrow();
        roomService.reconstructPopulation(dungeon.getRoom());
        return dungeon;
    }

    public DungeonStateDTO getDungeonState(UUID dungeonId) {
        return dungeonStateMapper.toDungeonStateDTO(getDungeon(dungeonId));
    }
}
