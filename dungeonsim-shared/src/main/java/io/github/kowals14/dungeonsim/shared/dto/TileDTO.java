package io.github.kowals14.dungeonsim.shared.dto;

import io.github.kowals14.dungeonsim.shared.enums.TileSurface;
import io.github.kowals14.dungeonsim.shared.enums.TileType;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;

import java.util.UUID;

public record TileDTO(
        UUID characterId,
        TileSurface surface,
        TileType type,
        Vector2D<Integer> coordinates
) { }
