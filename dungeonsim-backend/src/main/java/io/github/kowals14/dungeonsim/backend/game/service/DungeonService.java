package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.DungeonEntity;
import io.github.kowals14.dungeonsim.backend.game.entity.PlayerEntity;
import io.github.kowals14.dungeonsim.backend.game.entity.RoomEntity;
import io.github.kowals14.dungeonsim.backend.game.entity.RoundEntity;
import io.github.kowals14.dungeonsim.backend.game.enums.CommandResult;
import io.github.kowals14.dungeonsim.backend.game.enums.DungeonTier;
import io.github.kowals14.dungeonsim.backend.game.enums.RoomTier;
import io.github.kowals14.dungeonsim.backend.game.mapper.DungeonStateMapper;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.Dungeon;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Round;
import io.github.kowals14.dungeonsim.backend.game.repository.DungeonRepository;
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
    private final DungeonRepository dungeonRepository;
    private final SpawnerService spawnerService;
    private final Map<UUID, Dungeon> testDungeonMap;

    public DungeonService(
            PlayerService playerService,
            CharacterService characterService,
            RoundService roundService,
            DungeonStateMapper dungeonStateMapper,
            DungeonRepository dungeonRepository,
            SpawnerService spawnerService
    ) {
        this.dungeonStateMapper = dungeonStateMapper;
        this.dungeonRepository = dungeonRepository;
        this.spawnerService = spawnerService;
        this.testDungeonMap = new HashMap<UUID, Dungeon>();
        this.playerService = playerService;
        this.characterService = characterService;
        this.roundService = roundService;
    }

    public void createDungeon(
            UUID playerId,
            DungeonTier dungeonTier
    ) {
        PlayerEntity playerEntity = playerService.getPlayerEntity(playerId);

        List<RoomTier> roomTiers = new ArrayList<>();

        for (int i = 0; i < dungeonTier.getRandomRoomCount(new Random()); i++) {
            roomTiers.add(dungeonTier.getRandomRoomTier(new Random()));
        }

        RoomEntity roomEntity = new RoomEntity();
        RoundEntity roundEntity = new RoundEntity();

        DungeonEntity dungeonEntity = new DungeonEntity(
                dungeonTier,
                playerEntity,
                roomTiers,
                roomEntity,
                roundEntity
        );
        dungeonRepository.save(dungeonEntity);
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

        Vector2D<Integer> targetPosition = new Vector2D<Integer>(targetX, targetY);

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
            }
        }
    }

    public void roomCleared() { }

    public void playersDead() { }

    public Dungeon getDungeon(UUID dungeonId) {
        Optional<DungeonEntity> dungeonEntityOptional = dungeonRepository.findById(dungeonId);
        return dungeonEntityOptional.map(dungeonStateMapper::toDungeonModel)
                                    .orElse(null);
    }

    public DungeonStateDTO getDungeonState(UUID dungeonId) {
        return dungeonStateMapper.toDungeonStateDTO(getDungeon(dungeonId));
    }
}
