package io.github.kowals14.dungeonsim.backend.game.dto;

import java.util.List;
import java.util.UUID;

public record RoundDTO(
        List<UUID> turnOrder,
        int roundCount,
        UUID currentTurn
) { }
