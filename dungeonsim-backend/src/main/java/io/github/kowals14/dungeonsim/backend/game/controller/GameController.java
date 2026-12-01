package io.github.kowals14.dungeonsim.backend.game.controller;

import io.github.kowals14.dungeonsim.backend.game.enums.DungeonTier;
import io.github.kowals14.dungeonsim.shared.dto.ActionRequestDTO;
import io.github.kowals14.dungeonsim.backend.game.service.DungeonService;
import io.github.kowals14.dungeonsim.backend.game.service.PlayerService;
import io.github.kowals14.dungeonsim.shared.dto.DungeonStateDTO;
import io.github.kowals14.dungeonsim.shared.dto.PlayerDTO;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping ("/api")
public class GameController {

    private final DungeonService dungeonService;
    private final PlayerService playerService;

    public GameController(
            DungeonService dungeonService,
            PlayerService playerService
    ) {
        this.dungeonService = dungeonService;
        this.playerService = playerService;
    }

    @PostMapping ("/player")
    public DungeonStateDTO playerTurn(
            @RequestParam String userId,
            @RequestBody ActionRequestDTO actionRequestDTO
    ) {
        DungeonStateDTO dto = dungeonService.playerTurn(userId, actionRequestDTO);
        return dto;
    }

    @PostMapping ("/dungeon/create")
    public UUID createDungeon(
            @RequestParam (required = true) Integer playerID,
            @RequestParam (required = true) DungeonTier tier
    ) {
        return dungeonService.createDungeon(playerID, tier);
    }

    @GetMapping ("/dungeon/round")
    public String getRound(
            @RequestParam (required = true) UUID dungeonId
    ) {
        return dungeonService.getDungeon(dungeonId)
                             .getRound()
                             .toString();
    }

    @PostMapping ("/player/create")
    public Integer createPlayer(
            @RequestParam String name
    ) {
        return playerService.createPlayer(name);
    }

    @GetMapping ("/player/get")
    public PlayerDTO getPlayer(
            @RequestParam Integer id
    ) {
        return playerService.getPlayerDTO(id);
    }

    @GetMapping ("/test/dungeon/generate")
    public DungeonStateDTO testGenerateDungeon(
            @RequestParam (required = true) DungeonTier tier
    ) {
        return dungeonService.testGeneration(tier);
    }
}
