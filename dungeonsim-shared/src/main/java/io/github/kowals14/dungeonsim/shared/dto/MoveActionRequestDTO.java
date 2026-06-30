package io.github.kowals14.dungeonsim.shared.dto;

import io.github.kowals14.dungeonsim.shared.enums.ActionType;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;

import java.util.UUID;

public class MoveActionRequestDTO extends ActionRequestDTO {
    private Vector2D<Integer> targetPosition;

    public MoveActionRequestDTO(
            UUID actorId,
            Vector2D<Integer> actorPosition,
            Vector2D<Integer> targetPosition
    ) {
            super(actorId, actorPosition, ActionType.MOVE);
            this.targetPosition = targetPosition;
    }

    public Vector2D<Integer> getTargetPosition() { return targetPosition; }

    public void setTargetPosition(Vector2D<Integer> targetPosition) {
        this.targetPosition = targetPosition;
    }
}
