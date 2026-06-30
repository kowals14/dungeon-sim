package io.github.kowals14.dungeonsim.shared.dto;

import io.github.kowals14.dungeonsim.shared.enums.ActionType;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;

import java.util.UUID;

public class PassActionRequestDTO extends ActionRequestDTO {

    public PassActionRequestDTO(
            UUID actorId,
            Vector2D<Integer> actorPosition,
            ActionType actionType
    ) {
        super(actorId, actorPosition, ActionType.PASS);
    }

}
