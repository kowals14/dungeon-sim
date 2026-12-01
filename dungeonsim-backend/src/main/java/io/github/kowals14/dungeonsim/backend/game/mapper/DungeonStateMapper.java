package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.entity.Character;
import io.github.kowals14.dungeonsim.backend.game.entity.Dungeon;
import io.github.kowals14.dungeonsim.backend.game.entity.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.backend.game.dto.ActionRequestDTO;
import io.github.kowals14.dungeonsim.backend.game.dto.CharacterDTO;
import io.github.kowals14.dungeonsim.backend.game.dto.DungeonStateDTO;
import io.github.kowals14.dungeonsim.backend.game.dto.TileDTO;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class DungeonStateMapper {
    private final RoomMapper roomMapper;
    private final RoundMapper roundMapper;
    private final CharacterMapper characterMapper;
    private final PlayerMapper playerMapper;

    public DungeonStateMapper(
            RoomMapper roomMapper,
            RoundMapper roundMapper,
            CharacterMapper characterMapper,
            PlayerMapper playerMapper
    ) {
        this.roomMapper = roomMapper;
        this.roundMapper = roundMapper;
        this.characterMapper = characterMapper;
        this.playerMapper = playerMapper;
    }

    public DungeonStateDTO toDungeonStateDTO(Dungeon dungeon, List<ActionRequestDTO> actionLog) {
        if (dungeon == null) {
            return null;
        }

        Room room = dungeon.getRoom();
        Set<CharacterDTO> characterDTOSet = new HashSet<>();

        for (Map.Entry<UUID, Character> characterEntry : room.getRoomPopulation()
                                                             .getCharacters()
                                                             .entrySet()) {
            characterDTOSet.add(characterMapper.toCharacterDTO(
                    characterEntry.getValue(),
                    room.getRoomPopulation()
                        .getPosition(characterEntry.getKey())
            ));
        }

        List<TileDTO> tileDTOList = new ArrayList<>();

        for (Tile tile : room.getTiles()) {
            tileDTOList.add(new TileDTO(
                    tile.getActorId(),
                    tile.getSurface(),
                    tile.getType(),
                    new Vector2D<>(tile.getX(), tile.getY())
            ));
        }

        DungeonStateDTO dungeonStateDTO = new DungeonStateDTO(
                dungeon.getPlayer().getId(),
                dungeon.getPlayer().getCharacter().getUuid(),
                characterDTOSet,
                tileDTOList,
                roundMapper.toRoundDTO(dungeon.getRound()),
                actionLog
        );

        System.out.println("Action log size in mapper: " + actionLog.size());
        return dungeonStateDTO;
    }
}
