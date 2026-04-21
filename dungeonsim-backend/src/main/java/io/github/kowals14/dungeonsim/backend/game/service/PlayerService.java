package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.CharacterEntity;
import io.github.kowals14.dungeonsim.backend.game.entity.PlayerCharacterEntity;
import io.github.kowals14.dungeonsim.backend.game.entity.PlayerEntity;
import io.github.kowals14.dungeonsim.backend.game.mapper.PlayerMapper;
import io.github.kowals14.dungeonsim.backend.game.mapper.WeaponMapper;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.model.StatBlock;
import io.github.kowals14.dungeonsim.backend.game.repository.PlayerRepository;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;
import io.github.kowals14.dungeonsim.shared.enums.WeaponType;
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
    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;
    private final WeaponMapper weaponMapper;

    public PlayerService(PlayerRepository playerRepository, PlayerMapper playerMapper, WeaponMapper weaponMapper) {
        this.playerRepository = playerRepository;
        this.playerMapper = playerMapper;
        this.weaponMapper = weaponMapper;
    }

    //TODO: Currently trying to create more than one player throws an error due to making a duplicate "Sword" object,
    // generate a UUID for weapons instead or consider retrieving them from an existing pool of weapons stored in DB
    public void createPlayer(String name) {
        PlayerCharacterEntity playerCharacterEntity = new PlayerCharacterEntity();
        playerCharacterEntity.setName(name);
        playerCharacterEntity.setType(CharacterType.PC);
        playerCharacterEntity.setWeapon(weaponMapper.toWeaponEntity(new Weapon()));
        playerCharacterEntity.setStatBlock(new StatBlock(5, 5 ,5, 5));
        playerCharacterEntity.setStatus(CharacterStatus.ALIVE);

        PlayerEntity playerEntity = new PlayerEntity(playerCharacterEntity);

        playerRepository.save(playerEntity);
    }

    public Player getPlayer(UUID playerId) {
        return testPlayerMap.get(playerId);
    }

}
