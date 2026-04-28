package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.entity.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.shared.dto.RoomDTO;
import io.github.kowals14.dungeonsim.shared.dto.TileDTO;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RoomMapper {
    private final TileMapper tileMapper;

    public RoomMapper(TileMapper tileMapper) {
        this.tileMapper = tileMapper;
    }

    public RoomDTO toRoomDTO(Room room) {
        List<TileDTO> tileDTOList = new ArrayList<>();

        for (Tile tile : room.getTiles()) {
            tileDTOList.add(new TileDTO(
                    tile.getActorId(),
                    tile.getSurface(),
                    tile.getType(),
                    tile.getX(),
                    tile.getY()
            ));
        }

        return new RoomDTO(
                tileDTOList,
                room.getRoomPopulation()
                    .getCharacterPositions()
        );
    }
}
