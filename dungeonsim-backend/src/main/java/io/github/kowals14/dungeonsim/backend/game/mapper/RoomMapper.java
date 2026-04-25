package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.shared.dto.RoomDTO;
import io.github.kowals14.dungeonsim.shared.dto.TileDTO;
import io.github.kowals14.dungeonsim.shared.utility.Matrix;
import org.springframework.stereotype.Component;

@Component
public class RoomMapper {
    private final TileMapper tileMapper;

    public RoomMapper(TileMapper tileMapper) {
        this.tileMapper = tileMapper;
    }

    public RoomDTO toRoomDTO(Room room) {
        Matrix<Tile> tileMatrix = room.getTiles();
        int width = tileMatrix.getWidth();
        int height = tileMatrix.getHeight();

        Matrix<TileDTO> tileDTOMatrix = new Matrix<>(
                width,
                height
        );

        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                tileDTOMatrix.set(
                        i,
                        j,
                        tileMapper.toTileDTO(tileMatrix.get(
                                i,
                                j
                        ))
                );
            }
        }

        return new RoomDTO(
                room.getRoomId(),
                tileDTOMatrix,
                room.getCharacterPositions()
        );
    }
}
