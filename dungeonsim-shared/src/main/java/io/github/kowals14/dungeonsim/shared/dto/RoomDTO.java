package io.github.kowals14.dungeonsim.shared.dto;

import java.util.List;

public record RoomDTO(
        List<TileDTO> tiles
) { }
