package io.github.kowals14.dungeonsim.backend.game.controller;

import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.Dungeon;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.service.CharacterService;
import io.github.kowals14.dungeonsim.backend.game.service.DungeonService;
import io.github.kowals14.dungeonsim.shared.dto.DungeonStateDTO;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class GameController {

    private final DungeonService dungeonService;

    public GameController(DungeonService dungeonService) {
        this.dungeonService = dungeonService;
    }

    @GetMapping("/room")
    public Room getRoom() {
        return new Room();
    }

    @PostMapping("/character/command")
    public String commandCharacter(
            @RequestParam(required = true) UUID dungeonId,
            @RequestParam(required = true) UUID actorId,
            @RequestParam(required = true) String command,
            @RequestParam(required = true) int targetX,
            @RequestParam(required = true) int targetY
    ) {
        dungeonService.commandCharacter(
                dungeonId,
                actorId,
                command,
                targetX,
                targetY
        );
        return "received";
    }

    @PostMapping("/dungeon/create")
    public String createDungeon(
            @RequestParam(required = true) UUID playerID
    ) {
        dungeonService.createDungeon(playerID);
        return "received";
    }

    @GetMapping("/dungeon/round")
    public String getRound(
            @RequestParam(required = true) UUID dungeonId
    ) {
        return dungeonService.getDungeon(dungeonId).getCurrentRoom().getRound().toString();
    }
}
