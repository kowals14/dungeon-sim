package io.github.kowals14.dungeonsim.shared.dto;

import io.github.kowals14.dungeonsim.shared.utility.Matrix;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public record RoomDTO(
        List<TileDTO> tiles,
        Map<UUID, Vector2D<Integer>> characterPositions
) {}
