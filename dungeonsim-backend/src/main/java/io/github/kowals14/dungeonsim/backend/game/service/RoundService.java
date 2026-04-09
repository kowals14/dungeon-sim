package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.model.Room;
import org.springframework.stereotype.Service;

@Service
public class RoundService {

    public boolean validateTurn(Room room) {
        //if(room.getRound().getCurrentTurn() != actorId) { System.out.println("Invalid turn"); return; }
        return true;
    }
}
