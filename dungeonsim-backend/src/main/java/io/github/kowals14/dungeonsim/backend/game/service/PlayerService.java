package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.PlayerCharacterEntity;
import io.github.kowals14.dungeonsim.backend.game.entity.PlayerEntity;
import io.github.kowals14.dungeonsim.backend.game.entity.WeaponEntity;
import io.github.kowals14.dungeonsim.backend.game.mapper.PlayerMapper;
import io.github.kowals14.dungeonsim.backend.game.mapper.WeaponMapper;
import io.github.kowals14.dungeonsim.backend.game.model.StatBlock;
import io.github.kowals14.dungeonsim.backend.game.repository.PlayerRepository;
import io.github.kowals14.dungeonsim.backend.game.repository.WeaponRepository;
import io.github.kowals14.dungeonsim.shared.dto.PlayerDTO;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.backend.game.model.Player;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
public class PlayerService {

    private Map<UUID, Player> testPlayerMap;
    private final PlayerRepository playerRepository;
    private final WeaponRepository weaponRepository;
    private final PlayerMapper playerMapper;

    public PlayerService(PlayerRepository playerRepository, WeaponRepository weaponRepository, PlayerMapper playerMapper, WeaponMapper weaponMapper) {
        this.playerRepository = playerRepository;
        this.weaponRepository = weaponRepository;
        this.playerMapper = playerMapper;
    }

    public void createPlayer(String name) {
        WeaponEntity weaponEntity = weaponRepository.findById("Longsword").orElseThrow();

        PlayerCharacterEntity playerCharacterEntity = new PlayerCharacterEntity(
                name,
                new StatBlock(5, 5 ,5, 5),
                weaponEntity,
                CharacterStatus.ALIVE
        );

        PlayerEntity playerEntity = new PlayerEntity(playerCharacterEntity);

        playerRepository.save(playerEntity);
    }

    public Player getPlayer(UUID playerId) {
        Optional<PlayerEntity> playerEntityOptional = playerRepository.findById(playerId);
        return playerEntityOptional.map(playerMapper::toPlayerModel).orElse(null);
    }

    public PlayerDTO getPlayerDTO(UUID uuid) {
        Player player = getPlayer(uuid);
        if(player != null) {
            return playerMapper.toPlayerDTO(player);
        }
        else return null;
    }

}
