package io.github.kowals14.dungeonsim.backend.game.model;

import java.util.*;

public class Round {
    private List<UUID> turnOrder;
    private int currentTurnIndex;

    public Round() {
        turnOrder = new ArrayList<>();
        currentTurnIndex = 0;
    }

    public Round(Round round) {
        this.turnOrder = round.turnOrder;
        this.currentTurnIndex = round.currentTurnIndex;
    }

    public Round(Set<UUID> actorIdSet, boolean shuffle) {
        turnOrder = new ArrayList<>(actorIdSet);
        currentTurnIndex = 0;

        if(shuffle) {
            Collections.shuffle(turnOrder);
        }
    }

    public UUID getCurrentTurn() {
        return turnOrder.get(currentTurnIndex);
    }

    public void nextTurn() {
        assert(!turnOrder.isEmpty());
        currentTurnIndex = (currentTurnIndex + 1) % turnOrder.size();
    }

    @Override
    public String toString() {
        return "Round (turnOrder: " + turnOrder.toString() + ", currentTurnIndex: " + currentTurnIndex + ")";
    }
}
