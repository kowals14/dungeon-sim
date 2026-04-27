package io.github.kowals14.dungeonsim.backend.game.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table (name = "round")
public class RoundEntity {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column (name = "round_id")
    private UUID roundId;

    @ElementCollection
    @CollectionTable (name = "round_turn_order", joinColumns = @JoinColumn (name = "round_id"))
    @Column (name = "character_id")
    @OrderColumn (name = "turn_index")
    private List<UUID> turnOrder = new ArrayList<>();

    private int currentTurnIndex;
    private int roundCount;

    @OneToOne
    @JoinColumn(name = "dungeon_id")
    private DungeonEntity dungeonEntity;

    public RoundEntity() { }

    public RoundEntity(
            List<UUID> turnOrder,
            RoomEntity room
    ) {
        this.turnOrder = new ArrayList<>(turnOrder);
        this.currentTurnIndex = 0;
        this.roundCount = 0;
    }

    public UUID getRoundId() { return roundId; }

    public List<UUID> getTurnOrder() { return turnOrder; }

    public int getCurrentTurnIndex() { return currentTurnIndex; }

    public void setCurrentTurnIndex(int currentTurnIndex) {
        this.currentTurnIndex = currentTurnIndex;
    }

    public int getRoundCount() { return roundCount; }

    public void setRoundCount(int roundCount) { this.roundCount = roundCount; }
}