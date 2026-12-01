package io.github.kowals14.dungeonsim.backend.game.dto;

import io.github.kowals14.dungeonsim.backend.game.enums.ActionType;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;

import java.util.UUID;

public class AttackActionRequestDTO extends ActionRequestDTO {
    private Vector2D<Integer> targetPosition;
    private UUID targetId;

    public AttackActionRequestDTO(
            UUID actorId,
            UUID targetId,
            Vector2D<Integer> actorPosition,
            Vector2D<Integer> targetPosition
    ) {
        super(actorId, actorPosition, ActionType.ATTACK);
        this.targetPosition = targetPosition;
        this.targetId = targetId;
    }

    public Vector2D<Integer> getTargetPosition() { return targetPosition; }

    public void setTargetPosition(Vector2D<Integer> targetPosition) {
        this.targetPosition = targetPosition;
    }

    public UUID getTargetId() { return targetId; }

    public void setTargetId(UUID targetId) { this.targetId = targetId; }
}
