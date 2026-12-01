package io.github.kowals14.dungeonsim.backend.game.dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.kowals14.dungeonsim.backend.game.enums.ActionType;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;

import java.util.Objects;
import java.util.UUID;

@JsonTypeInfo (use = JsonTypeInfo.Id.NAME, property = "actionType")
@JsonSubTypes (
        {
                @JsonSubTypes.Type (value = MoveActionRequestDTO.class, name = "MOVE"),
                @JsonSubTypes.Type (value = AttackActionRequestDTO.class, name = "ATTACK"),
                @JsonSubTypes.Type (value = PassActionRequestDTO.class, name = "PASS")
        }
)
public abstract class ActionRequestDTO {
    private UUID actorId;
    private Vector2D<Integer> actorPosition;
    private ActionType actionType;

    public ActionRequestDTO(
            UUID actorId,
            Vector2D<Integer> actorPosition,
            ActionType actionType
    ) {
        this.actorId = actorId;
        this.actorPosition = actorPosition;
        this.actionType = actionType;
    }

    public Vector2D<Integer> getActorPosition() { return actorPosition; }

    public void setActorPosition(Vector2D<Integer> actorPosition) {
        this.actorPosition = actorPosition;
    }

    public UUID getActorId() { return actorId; }

    public void setActorId(UUID actorId) { this.actorId = actorId; }

    public ActionType getActionType() { return actionType; }

    public void setActionType(ActionType actionType) {
        this.actionType = actionType;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ActionRequestDTO that)) return false;
        return Objects.equals(actorId, that.actorId) &&
               Objects.equals(actorPosition, that.actorPosition) &&
               actionType == that.actionType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(actorId, actorPosition, actionType);
    }
}