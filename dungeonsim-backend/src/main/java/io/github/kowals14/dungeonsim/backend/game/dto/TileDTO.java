package io.github.kowals14.dungeonsim.backend.game.dto;

import io.github.kowals14.dungeonsim.backend.game.enums.TileSurface;
import io.github.kowals14.dungeonsim.backend.game.enums.TileType;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;

import java.util.UUID;

public record TileDTO(
        UUID characterId,
        TileSurface surface,
        TileType type,
        Vector2D<Integer> coordinates
) { }
