package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.*;
import io.github.kowals14.dungeonsim.backend.game.entity.Character;
import io.github.kowals14.dungeonsim.backend.game.enums.CommandResult;
import io.github.kowals14.dungeonsim.backend.game.enums.DungeonTier;
import io.github.kowals14.dungeonsim.backend.game.enums.RoomTier;
import io.github.kowals14.dungeonsim.backend.game.mapper.DungeonStateMapper;
import io.github.kowals14.dungeonsim.backend.game.repository.DungeonRepository;
import io.github.kowals14.dungeonsim.backend.game.dto.ActionRequestDTO;
import io.github.kowals14.dungeonsim.backend.game.dto.AttackActionRequestDTO;
import io.github.kowals14.dungeonsim.backend.game.dto.DungeonStateDTO;
import io.github.kowals14.dungeonsim.backend.game.dto.MoveActionRequestDTO;
import io.github.kowals14.dungeonsim.backend.game.enums.ActionType;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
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
        List<ActionRequestDTO> actionLog = new ArrayList<>();

        Random random = new Random();
        for (int i = 0; i < dungeonTier.getRandomRoomCount(random); i++) {
            roomTiers.add(dungeonTier.getRandomRoomTier(random));
        }

        Player pc = playerService.getPlayer(playerService.createPlayer("Test"));

        Dungeon dungeon = new Dungeon(dungeonTier, roomTiers, pc, new Room(), new Round());

        roomService.generateRoom(dungeon);
        spawnerService.spawnCharacters(dungeon);

        if (dungeon.getRound()
                   .getCurrentTurn() != dungeon.getPlayer()
                                               .getCharacter()
                                               .getUuid()) {
            getNpcTurns(dungeon, actionLog);
        }

        dungeonRepository.save(dungeon);

        return dungeonStateMapper.toDungeonStateDTO(dungeon, actionLog);
    }

    public UUID createDungeon(
            Integer playerId,
            DungeonTier dungeonTier
    ) {
        Player player = playerService.getPlayer(playerId);

        List<RoomTier> roomTiers = new ArrayList<>();

        Random random = new Random();
        for (int i = 0; i < dungeonTier.getRandomRoomCount(random); i++) {
            roomTiers.add(dungeonTier.getRandomRoomTier(random));
        }

        Dungeon dungeon = new Dungeon(dungeonTier, roomTiers, player, new Room(), new Round());

        roomService.generateRoom(dungeon);
        spawnerService.spawnCharacters(dungeon);
        dungeonRepository.save(dungeon);

        return dungeon.getUuid();
    }

    public Dungeon getDungeon(UUID dungeonId) {
        Dungeon dungeon = dungeonRepository.findById(dungeonId)
                                           .orElseThrow();
        roomService.reconstructPopulation(dungeon.getRoom());
        return dungeon;
    }

    public Dungeon getDungeonFromUser(UUID userId) {
        Dungeon dungeon = dungeonRepository.findByPlayer_Uuid(userId)
                                           .orElseThrow();
        roomService.reconstructPopulation(dungeon.getRoom());
        return dungeon;
    }

    private CommandResult processActionRequest(
            Room room,
            ActionRequestDTO actionRequestDTO,
            List<ActionRequestDTO> actionLog
    ) {
        UUID actorId = actionRequestDTO.getActorId();
        Character actor = room.getRoomPopulation()
                              .getCharacter(actorId);
        Vector2D<Integer> actorPosition = actionRequestDTO.getActorPosition();

        if (roomService.validateActorPosition(room, actorId, actorPosition)) {
            switch (actionRequestDTO.getActionType()) {
                case ATTACK -> {
                    Vector2D<Integer> targetPosition =
                            ((AttackActionRequestDTO) actionRequestDTO).getTargetPosition();
                    UUID targetId = ((AttackActionRequestDTO) actionRequestDTO).getTargetId();

                    if (roomService.validateActorPosition(room, targetId, targetPosition)) {
                        if (characterService.commandCharacter(
                                                    room,
                                                    actor,
                                                    actorPosition,
                                                    targetPosition,
                                                    ActionType.ATTACK
                                            )
                                            .equals(CommandResult.COMMAND_SUCCESS)) {
                            actionLog.add(actionRequestDTO);
                            return CommandResult.COMMAND_SUCCESS;
                        }
                    }
                }
                case MOVE -> {
                    Vector2D<Integer> targetPosition =
                            ((MoveActionRequestDTO) actionRequestDTO).getTargetPosition();
                    if (characterService.commandCharacter(
                                                room,
                                                actor,
                                                actorPosition,
                                                targetPosition,
                                                ActionType.MOVE
                                        )
                                        .equals(CommandResult.COMMAND_SUCCESS)) {
                        actionLog.add(actionRequestDTO);
                        return CommandResult.COMMAND_SUCCESS;
                    }
                }
                case PASS -> {

                    actionLog.add(actionRequestDTO);
                    return CommandResult.COMMAND_SUCCESS;
                }
            }
        }

        return CommandResult.COMMAND_FAILED;
    }

    private void getNpcTurns(
            Dungeon dungeon,
            List<ActionRequestDTO> actionLog
    ) {
        Room room = dungeon.getRoom();
        Round round = dungeon.getRound();
        UUID playerCharacterId = dungeon.getPlayer()
                                        .getCharacter()
                                        .getUuid();

        boolean isPlayerTurn = round.getCurrentTurn()
                                    .equals(playerCharacterId);
        boolean roundActive = true;

        while (!isPlayerTurn && roundActive) {
            switch (roundService.hasWinner(room, round)) {
                case ROOM_NOT_CLEARED -> {
                    processActionRequest(
                            room,
                            characterService.getNPCAction(dungeon, round.getCurrentTurn()),
                            actionLog
                    );
                    dungeonRepository.save(dungeon);
                    round.nextTurn();
                }
                case ROOM_CLEARED -> {
                    dungeon.setRoomIndex(dungeon.getRoomIndex() + 1);
                    roundActive = false;
                }
                case PLAYERS_DEAD -> roundActive = false;
            }

            isPlayerTurn = round.getCurrentTurn()
                                .equals(playerCharacterId);
        }
    }

    public DungeonStateDTO playerTurn(
            String userId,
            ActionRequestDTO actionRequestDTO
    ) {
        List<ActionRequestDTO> actionLog = new ArrayList<>();
        Dungeon dungeon = getDungeonFromUser(UUID.fromString(userId));

        if (playerService.isPlayerActor(Integer.getInteger(userId), actionRequestDTO.getActorId())) {

            if (dungeon.getRound()
                       .getCurrentTurn()
                       .equals(actionRequestDTO.getActorId())) {
                Room room = dungeon.getRoom();

                if (processActionRequest(
                        room,
                        actionRequestDTO,
                        actionLog
                ).equals(CommandResult.COMMAND_SUCCESS)) {
                    dungeon.getRound()
                           .nextTurn();
                    getNpcTurns(dungeon, actionLog);
                }
            }
        }

        dungeonRepository.save(dungeon);

        System.out.println("Action log size before mapper: " + actionLog.size());
        return dungeonStateMapper.toDungeonStateDTO(dungeon, actionLog);
    }
}

