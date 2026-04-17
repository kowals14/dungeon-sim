package io.github.kowals14.dungeonsim.shared.dto;

import java.util.Set;

public record DungeonStateDTO(
    Set<CharacterDTO> characterSet,
    RoomDTO currentRoom,
    RoundDTO round
) {}
