package io.github.kowals14.dungeonsim.backend.game.controller;

import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.service.CharacterService;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class GameController {

    private final CharacterService characterService;

    public GameController(CharacterService characterService) {
        this.characterService = characterService;
    }

    @GetMapping("/room")
    public Room getRoom() {
        return new Room();
    }

    @PostMapping("/character/command")
    public String commandCharacter(
            @RequestParam(required = true) UUID dungeonId,
            @RequestParam(required = true) UUID characterId,
            @RequestParam(required = true) String command,
            @RequestParam(required = true) int targetX,
            @RequestParam(required = true) int targetY
    ) {
        characterService.commandCharacter(
                dungeonId,
                characterId,
                command,
                targetX,
                targetY
        );
        return "received";
    }
}
