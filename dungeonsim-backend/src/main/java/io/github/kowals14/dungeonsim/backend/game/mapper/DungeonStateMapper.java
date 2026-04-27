package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.entity.DungeonEntity;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.Dungeon;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.shared.dto.CharacterDTO;
import io.github.kowals14.dungeonsim.shared.dto.DungeonStateDTO;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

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

    public DungeonStateDTO toDungeonStateDTO(Dungeon dungeon) {
        if (dungeon == null) {
            return null;
        }

        Room room = dungeon.getRoom();
        Set<CharacterDTO> characterDTOSet = new HashSet<>();

        for (Map.Entry<UUID, Character> characterEntry : room.getRoomPopulation()
                                                             .getCharacters()
                                                             .entrySet()) {
            characterDTOSet.add(characterMapper.toCharacterDTO(characterEntry.getValue()));
        }

        return new DungeonStateDTO(
                characterDTOSet,
                roomMapper.toRoomDTO(room),
                roundMapper.toRoundDTO(dungeon.getRound())
        );
    }

    public Dungeon toDungeonModel(DungeonEntity dungeonEntity) {
        return new Dungeon(
                dungeonEntity.getDungeonId(),
                dungeonEntity.getTier(),
                playerMapper.toPlayerModel(dungeonEntity.getOwner()),
                dungeonEntity.getRoomTiers(),
                roomMapper.toRoomModel(dungeonEntity.getCurrentRoom()),
                roundMapper.toRoundModel(dungeonEntity.getRound())
        );
    }
}
