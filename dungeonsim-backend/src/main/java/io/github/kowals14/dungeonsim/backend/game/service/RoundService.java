package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Round;
import org.apache.tomcat.util.net.TLSClientHelloExtractor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class RoundService {

    public boolean validateTurn(Room room, Character actor) {
        UUID actorId = actor.getCharacterId();


        if(room.getRound().getCurrentTurn() != actorId) {
            System.out.println("Invalid turn for actorId: " + actorId + ", current turn is actorId: "
                    + room.getRound().getCurrentTurn());
            return false;
        }
        else if(actor.getStatus() == CharacterStatus.DEAD) {
            room.getRound().nextTurn();
            System.out.println("Invalid turn for actorId: " + actorId + ", they are dead. Current turn is actorId: "
                    + room.getRound().getCurrentTurn());
            return false;
        }

        return true;
    }

    public void resetRound(Room room) { room.setRound(new Round(room.getCharacters().keySet(), true)); }

    public void nextTurn(Room room) { room.getRound().nextTurn(); }
}
