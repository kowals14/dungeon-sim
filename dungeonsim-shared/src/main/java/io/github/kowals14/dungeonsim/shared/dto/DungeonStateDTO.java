package io.github.kowals14.dungeonsim.shared.dto;

import java.util.List;
import java.util.Set;

public record DungeonStateDTO(
    Set<CharacterDTO> characterSet,
    List<TileDTO> tiles,
    RoundDTO round
) {}
