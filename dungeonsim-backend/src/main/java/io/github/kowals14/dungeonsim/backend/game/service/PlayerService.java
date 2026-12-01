package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.Player;
import io.github.kowals14.dungeonsim.backend.game.entity.PlayerCharacter;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterClass;
import io.github.kowals14.dungeonsim.backend.game.enums.Species;
import io.github.kowals14.dungeonsim.backend.game.mapper.PlayerMapper;
import io.github.kowals14.dungeonsim.backend.game.model.Attributes;
import io.github.kowals14.dungeonsim.backend.game.model.CharacterBase;
import io.github.kowals14.dungeonsim.backend.game.repository.PlayerRepository;
import io.github.kowals14.dungeonsim.backend.game.repository.WeaponRepository;
import io.github.kowals14.dungeonsim.backend.game.dto.PlayerDTO;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterTier;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final WeaponRepository weaponRepository;
    private final PlayerMapper playerMapper;

    public PlayerService(
            PlayerRepository playerRepository,
            WeaponRepository weaponRepository,
            PlayerMapper playerMapper
    ) {
        this.playerRepository = playerRepository;
        this.weaponRepository = weaponRepository;
        this.playerMapper = playerMapper;
    }

    public Integer createPlayer(String name) {
        PlayerCharacter playerCharacter = new PlayerCharacter(
                name,
                new CharacterBase(new Attributes(2, 4, 3, 7), Species.GNOME, CharacterClass.CLERIC),
                weaponRepository.findById("Spear")
                                .orElseThrow(),
                CharacterStatus.ALIVE,
                CharacterTier.PLAYER
        );

        Player player = new Player(playerCharacter);

        playerRepository.save(player);

        return player.getId();
    }

    public Player getPlayer(Integer playerId) {
        return playerRepository.findById(playerId)
                               .orElseThrow();
    }

    public boolean isPlayerActor(Integer playerId, UUID actorId) {
        Player player =  getPlayer(playerId);
        return player.getCharacter().getUuid().equals(actorId);
    }

    public PlayerDTO getPlayerDTO(Integer uuid) {
        Player player = getPlayer(uuid);
        if (player != null) {
            return playerMapper.toPlayerDTO(player);
        } else return null;
    }

}
