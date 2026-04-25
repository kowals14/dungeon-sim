package io.github.kowals14.dungeonsim.backend.game.model;

import java.util.*;

public class Round {
    private final List<UUID> turnOrder;
    private int roundCount;
    private int currentTurnIndex;
    private boolean isOver;

    public Round() {
        turnOrder = new ArrayList<>();
        roundCount = 0;
        currentTurnIndex = 0;
        isOver = false;
    }

    public Round(Round round) {
        this.turnOrder = round.turnOrder;
        this.roundCount = round.roundCount;
        this.currentTurnIndex = round.currentTurnIndex;
        this.isOver = round.isOver;
    }

    public Round(
            Set<UUID> actorIdSet,
            boolean shuffle
    ) {
        turnOrder = new ArrayList<>(actorIdSet);
        roundCount = 0;
        currentTurnIndex = 0;
        isOver = false;

        if (shuffle) {
            Collections.shuffle(turnOrder);
        }
    }

    public List<UUID> getTurnOrder() {
        return turnOrder;
    }

    public UUID getCurrentTurn() {
        return turnOrder.get(currentTurnIndex);
    }

    public int getRoundCount() { return roundCount; }

    public void nextTurn() {
        assert (!turnOrder.isEmpty());
        currentTurnIndex = (currentTurnIndex + 1) % turnOrder.size();
        if (currentTurnIndex == 0) { roundCount++; }
    }

    public boolean isOver() {
        return isOver;
    }

    public void setOver(boolean over) {
        isOver = over;
    }

    @Override
    public String toString() {
        return "Round (turnOrder: " + turnOrder.toString() + ", currentTurnIndex: " +
               currentTurnIndex + ", roundCount: " + roundCount + ")";
    }
}
