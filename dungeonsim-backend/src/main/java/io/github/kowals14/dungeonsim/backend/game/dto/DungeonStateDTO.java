package io.github.kowals14.dungeonsim.backend.game.dto;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public record DungeonStateDTO(
        Integer playerId,
        UUID playerCharacterId,
        Set<CharacterDTO> characterSet,
        List<TileDTO> tiles,
        RoundDTO round,
        List<ActionRequestDTO> actionLog
) {
    public DungeonStateDTO {

    }
}
