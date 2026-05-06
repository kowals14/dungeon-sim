package io.github.kowals14.dungeonsim.shared.dto;

import io.github.kowals14.dungeonsim.shared.utility.Vector2D;

import java.util.UUID;

public record PlayerDTO(
        UUID playerId,
        UUID characterId
) {}
