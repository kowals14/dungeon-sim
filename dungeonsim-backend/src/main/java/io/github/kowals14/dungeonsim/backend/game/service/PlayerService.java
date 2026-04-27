package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.PlayerCharacterInstanceEntity;
import io.github.kowals14.dungeonsim.backend.game.entity.PlayerEntity;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterClass;
import io.github.kowals14.dungeonsim.backend.game.enums.Species;
import io.github.kowals14.dungeonsim.backend.game.mapper.PlayerMapper;
import io.github.kowals14.dungeonsim.backend.game.mapper.WeaponMapper;
import io.github.kowals14.dungeonsim.backend.game.model.Attributes;
import io.github.kowals14.dungeonsim.backend.game.model.CharacterBase;
import io.github.kowals14.dungeonsim.backend.game.model.Player;
import io.github.kowals14.dungeonsim.backend.game.repository.CharacterTemplateRepository;
import io.github.kowals14.dungeonsim.backend.game.repository.PlayerRepository;
import io.github.kowals14.dungeonsim.backend.game.repository.WeaponRepository;
import io.github.kowals14.dungeonsim.shared.dto.PlayerDTO;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final WeaponRepository weaponRepository;
    private final PlayerMapper playerMapper;

    public PlayerService(
            PlayerRepository playerRepository,
            WeaponRepository weaponRepository,
            PlayerMapper playerMapper,
            WeaponMapper weaponMapper,
            CharacterTemplateRepository characterTemplateRepository
    ) {
        this.playerRepository = playerRepository;
        this.weaponRepository = weaponRepository;
        this.playerMapper = playerMapper;
    }

    public void createPlayer(String name) {
        PlayerCharacterInstanceEntity playerCharacterEntity = new PlayerCharacterInstanceEntity(
                name,
                new CharacterBase(new Attributes(2, 4, 3, 7), Species.GNOME, CharacterClass.CLERIC),
                weaponRepository.findById("Spear")
                                .orElseThrow(),
                CharacterStatus.ALIVE
        );

        PlayerEntity playerEntity = new PlayerEntity(playerCharacterEntity);

        playerRepository.save(playerEntity);
    }

    public Player getPlayer(UUID playerId) {
        Optional<PlayerEntity> playerEntityOptional = playerRepository.findById(playerId);
        return playerEntityOptional.map(playerMapper::toPlayerModel)
                                   .orElse(null);
    }

    public PlayerEntity getPlayerEntity(UUID playerId) {
        Optional<PlayerEntity> playerEntityOptional = playerRepository.findById(playerId);
        return playerEntityOptional.orElse(null);
    }

    public PlayerDTO getPlayerDTO(UUID uuid) {
        Player player = getPlayer(uuid);
        if (player != null) {
            return playerMapper.toPlayerDTO(player);
        } else return null;
    }

}
