package io.github.kowals14.dungeonsim.backend.game.dto;

import io.github.kowals14.dungeonsim.backend.game.enums.ActionType;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;

import java.util.UUID;

public class PassActionRequestDTO extends ActionRequestDTO {

    public PassActionRequestDTO(
            UUID actorId,
            Vector2D<Integer> actorPosition
    ) {
        super(actorId, actorPosition, ActionType.PASS);
    }

}
