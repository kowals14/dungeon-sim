package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.entity.Round;
import io.github.kowals14.dungeonsim.backend.game.dto.RoundDTO;
import org.springframework.stereotype.Component;

@Component
public class RoundMapper {
    public RoundDTO toRoundDTO(Round round) {
        return new RoundDTO(
                round.getTurnOrder(),
                round.getRoundCount(),
                round.getCurrentTurn()
        );
    }
}
