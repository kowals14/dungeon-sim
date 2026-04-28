package io.github.kowals14.dungeonsim.shared.dto;

import io.github.kowals14.dungeonsim.shared.enums.TileSurface;
import io.github.kowals14.dungeonsim.shared.enums.TileType;

import java.util.UUID;

public record TileDTO(
        UUID characterId,
        TileSurface surface,
        TileType type,
        int x,
        int y
) { }
