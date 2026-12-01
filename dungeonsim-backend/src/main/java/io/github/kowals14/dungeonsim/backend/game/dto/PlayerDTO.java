package io.github.kowals14.dungeonsim.backend.game.dto;

import java.util.UUID;

public record PlayerDTO(
        Integer playerId,
        UUID characterId
) { }
