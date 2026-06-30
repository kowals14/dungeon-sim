package io.github.kowals14.dungeonsim.backend.game.entity;

import jakarta.persistence.*;

import java.util.*;

@Entity
@Table (name = "round")
public class Round {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column (name = "round_id")
    private UUID uuid;

    @ElementCollection (fetch = FetchType.EAGER)
    @CollectionTable (name = "round_turn_order", joinColumns = @JoinColumn (name = "round_id"))
    @Column (name = "character_id")
    @OrderColumn (name = "turn_index")
    private List<UUID> turnOrder;

    private int currentTurnIndex;
    private int roundCount;

    @OneToOne
    @JoinColumn (name = "dungeon_id")
    private Dungeon dungeon;

    public Round() { }

    public Round(
            List<UUID> turnOrder,
            int roundCount,
            int currentTurnIndex
    ) {
        this.turnOrder = turnOrder;
        this.roundCount = roundCount;
        this.currentTurnIndex = currentTurnIndex;
    }

    public Round(
            Set<UUID> actorIdSet    
    ) {
        turnOrder = new ArrayList<>(actorIdSet);
        roundCount = 0;
        currentTurnIndex = 0;
    }

    public void shuffle() {
        Collections.shuffle(turnOrder);
        System.out.println("Turn order: " + turnOrder);
    }

    public List<UUID> getTurnOrder() {
        return turnOrder;
    }

    public UUID getCurrentTurn() {
        return getTurnOrder().get(currentTurnIndex);
    }

    public int getRoundCount() { return roundCount; }

    public void nextTurn() {
        assert (!turnOrder.isEmpty());
        currentTurnIndex = (currentTurnIndex + 1) % turnOrder.size();
        if (currentTurnIndex == 0) { roundCount++; }
    }

    @Override
    public String toString() {
        return "Round (turnOrder: " + turnOrder.toString() + ", currentTurnIndex: " +
               currentTurnIndex + ", roundCount: " + roundCount + ")";
    }
}
