package io.github.kowals14.dungeonsim.shared.dto;

import java.util.UUID;

public record PlayerDTO(
        Integer playerId,
        UUID characterId
) { }
