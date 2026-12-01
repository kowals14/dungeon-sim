package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.backend.game.dto.TileDTO;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
import org.springframework.stereotype.Component;

@Component
public class TileMapper {
    public TileDTO toTileDTO(Tile tile) {
        return new TileDTO(
                tile.getActorId(),
                tile.getSurface(),
                tile.getType(),
                new Vector2D<>(tile.getX(), tile.getY())
        );
    }
}
