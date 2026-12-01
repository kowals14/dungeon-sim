package io.github.kowals14.dungeonsim.backend.game.dto;

import java.util.List;

public record RoomDTO(
        List<TileDTO> tiles
) { }
