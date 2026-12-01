package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.Character;
import io.github.kowals14.dungeonsim.backend.game.entity.Room;
import io.github.kowals14.dungeonsim.backend.game.entity.Round;
import io.github.kowals14.dungeonsim.backend.game.enums.WinnerResult;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterStatus;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class RoundService {

    public boolean validateTurn(
            Round round,
            Character actor
    ) {
        UUID actorId = actor.getUuid();

        if (!round.getCurrentTurn()
                  .equals(actorId)) {
            System.out.println(
                    "Invalid turn for actorId: " + actorId + ", current turn is actorId: " +
                    round.getCurrentTurn());
            return false;
        } else if (actor.getStatus()
                        .equals(CharacterStatus.DEAD)) {
            round.nextTurn();
            System.out.println("Invalid turn for actorId: " + actorId +
                               ", they are dead. Current turn is actorId: " +
                               round.getCurrentTurn());
            return false;
        }

        return true;
    }

    public WinnerResult hasWinner(
            Room room,
            Round round
    ) {
        if (room.getRoomPopulation()
                .getPlayerCount() == 0) {
            System.out.println("All players dead.");
            return WinnerResult.PLAYERS_DEAD;
        } else if (room.getRoomPopulation()
                       .getNpcCount() == 0) {
            System.out.println("Room cleared.");
            return WinnerResult.ROOM_CLEARED;
        } else {
            System.out.println("Room still not cleared.");
            return WinnerResult.ROOM_NOT_CLEARED;
        }
    }
}
