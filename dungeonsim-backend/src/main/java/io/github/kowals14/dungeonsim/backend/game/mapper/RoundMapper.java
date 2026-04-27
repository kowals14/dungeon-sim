package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.entity.RoundEntity;
import io.github.kowals14.dungeonsim.backend.game.model.Round;
import io.github.kowals14.dungeonsim.shared.dto.RoundDTO;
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

    public Round toRoundModel(RoundEntity roundEntity) {
        return new Round(
                roundEntity.getTurnOrder(),
                roundEntity.getRoundCount(),
                roundEntity.getCurrentTurnIndex()
        );
    }
}
