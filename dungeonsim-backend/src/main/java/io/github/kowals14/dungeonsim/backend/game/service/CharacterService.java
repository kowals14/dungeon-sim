package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.AttackResult;
import io.github.kowals14.dungeonsim.backend.game.enums.CommandResult;
import io.github.kowals14.dungeonsim.backend.game.enums.MovementResult;
import io.github.kowals14.dungeonsim.backend.game.mapper.CharacterMapper;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.repository.CharacterRepository;
import io.github.kowals14.dungeonsim.backend.game.repository.CharacterTemplateRepository;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;
import org.springframework.stereotype.Service;


@Service
public class CharacterService {
    private final CombatService combatService;
    private final MovementService movementService;
    private final CharacterRepository characterRepository;
    private final CharacterMapper characterMapper;
    private final CharacterTemplateRepository characterTemplateRepository;

    public CharacterService(
            CombatService combatService,
            MovementService movementService,
            CharacterRepository characterRepository,
            CharacterMapper characterMapper,
            CharacterTemplateRepository characterTemplateRepository
    ) {
        this.combatService = combatService;
        this.movementService = movementService;
        this.characterRepository = characterRepository;
        this.characterMapper = characterMapper;
        this.characterTemplateRepository = characterTemplateRepository;
    }

    public CommandResult commandCharacter(
            Room room,
            Character actor,
            Vector2D<Integer> targetPosition,
            String command
    ) {
        switch (command) {
            case "attack":
                if (!combatService.attack(room, actor, targetPosition)
                                  .equals(AttackResult.SUCCESS)) {
                    return CommandResult.COMMAND_FAILED;
                }
                break;
            case "move":
                if (!movementService.move(room, actor, targetPosition)
                                    .equals(MovementResult.SUCCESS)) {
                    return CommandResult.COMMAND_FAILED;
                }
                break;
            default:
                return CommandResult.COMMAND_FAILED;
        }

        return CommandResult.COMMAND_SUCCESS;
    }

}