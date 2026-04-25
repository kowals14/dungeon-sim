package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.WinnerResult;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Round;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class RoundService {

    public boolean validateTurn(
            Round round,
            Character actor
    ) {

        if (!round.isOver()) {
            UUID actorId = actor.getUuid();

            if (round.getCurrentTurn() != actorId) {
                System.out.println(
                        "Invalid turn for actorId: " + actorId + ", current turn is actorId: " +
                        round.getCurrentTurn());
                return false;
            } else if (actor.getStatus() == CharacterStatus.DEAD) {
                round.nextTurn();
                System.out.println("Invalid turn for actorId: " + actorId +
                                   ", they are dead. Current turn is actorId: " +
                                   round.getCurrentTurn());
                return false;
            }

            return true;
        }

        System.out.println("Round is over.");
        return false;

    }

    public void resetRound(Room room) {
        room.setRound(new Round(
                room.getCharacters()
                    .keySet(), true
        ));
    }

    public WinnerResult hasWinner(Room room) {
        if (room.getPlayerCount() == 0) {
            System.out.println("All players dead.");
            room.getRound()
                .setOver(true);
            return WinnerResult.PLAYERS_DEAD;
        } else if (room.getNpcCount() == 0) {
            System.out.println("Room cleared.");
            room.getRound()
                .setOver(true);
            return WinnerResult.ROOM_CLEARED;
        } else {
            System.out.println("Room still not cleared.");
            return WinnerResult.ROOM_NOT_CLEARED;
        }
    }
}
