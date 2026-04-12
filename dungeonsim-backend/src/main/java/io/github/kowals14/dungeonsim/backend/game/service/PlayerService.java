package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.WeaponType;
import io.github.kowals14.dungeonsim.backend.game.model.Player;
import io.github.kowals14.dungeonsim.backend.game.model.Weapon;
import io.github.kowals14.dungeonsim.backend.game.utility.Dice;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class PlayerService {

    private Map<UUID, Player> testPlayerMap;

    public PlayerService() {
        testPlayerMap  = new HashMap<UUID, Player>();

        // TODO: GET RID OF THIS AND CONNECT TO REPO, THESE VALUES ARE MEANT ONLY FOR TESTING
        Player player = new Player(UUID.fromString("9a898009-ab15-4bae-98de-070bd43de221"));
        player.createCharacter("Bob", UUID.fromString("9287e03d-aca4-49bc-92ef-cdb8f82266ba"));

        player.getCharacter().setWeapon(
                new Weapon("Bow", new Dice(20), new Dice(6), WeaponType.RANGED, 2));
        testPlayerMap.put(player.getPlayerId(), player);
        System.out.println("Added " + player);
    }

    public Player getPlayer(UUID playerId) {
        return testPlayerMap.get(playerId);
    }

}
