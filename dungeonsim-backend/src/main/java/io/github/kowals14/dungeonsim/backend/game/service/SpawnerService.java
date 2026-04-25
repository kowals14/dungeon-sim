package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.CharacterTemplateEntity;
import io.github.kowals14.dungeonsim.backend.game.entity.NpcInstanceEntity;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterDifficulty;
import io.github.kowals14.dungeonsim.backend.game.enums.RoomTier;
import io.github.kowals14.dungeonsim.backend.game.mapper.CharacterMapper;
import io.github.kowals14.dungeonsim.backend.game.model.*;
import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.backend.game.repository.CharacterRepository;
import io.github.kowals14.dungeonsim.backend.game.repository.CharacterTemplateRepository;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;
import io.github.kowals14.dungeonsim.shared.enums.TileType;
import io.github.kowals14.dungeonsim.shared.utility.Matrix;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SpawnerService {
    private static final Map<RoomTier, Map<CharacterDifficulty, Integer>> SPAWN_TABLE = Map.of(
            RoomTier.TUTORIAL,
            Map.of(CharacterDifficulty.EASY, 1),
            RoomTier.EASY,
            Map.of(CharacterDifficulty.EASY, 2, CharacterDifficulty.MEDIUM, 1),
            RoomTier.MEDIUM,
            Map.of(
                    CharacterDifficulty.EASY,
                    1,
                    CharacterDifficulty.MEDIUM,
                    2,
                    CharacterDifficulty.HARD,
                    1
            ),
            RoomTier.HARD,
            Map.of(CharacterDifficulty.MEDIUM, 2, CharacterDifficulty.HARD, 2),
            RoomTier.ELITE,
            Map.of(CharacterDifficulty.HARD, 3, CharacterDifficulty.BOSS, 1),
            RoomTier.BOSS,
            Map.of(CharacterDifficulty.BOSS, 1)
    );
    private final CharacterMapper characterMapper;
    private final CharacterRepository characterRepository;
    private final CharacterTemplateRepository characterTemplateRepository;
    private final Random random = new Random();

    public SpawnerService(
            CharacterMapper characterMapper,
            CharacterRepository characterRepository,
            CharacterTemplateRepository characterTemplateRepository
    ) {
        this.characterMapper = characterMapper;
        this.characterRepository = characterRepository;
        this.characterTemplateRepository = characterTemplateRepository;
    }

    public Optional<NonPlayableCharacter> createNPC(UUID uuid) {
        CharacterTemplateEntity characterTemplateEntity = characterTemplateRepository.findById(uuid)
                                                                                     .orElse(null);

        if (characterTemplateEntity != null) {
            NpcInstanceEntity npcInstanceEntity = new NpcInstanceEntity(
                    characterTemplateEntity.getName(),
                    characterTemplateEntity.getCharacterBase(),
                    characterTemplateEntity.getWeaponEntity(),
                    CharacterStatus.ALIVE
            );

            characterRepository.save(npcInstanceEntity);
            return Optional.of((NonPlayableCharacter) characterMapper.toCharacterModel(
                    npcInstanceEntity));
        }

        return Optional.empty();
    }

    public void spawnCharacter(
            Room room,
            Character character,
            Vector2D<Integer> targetVec
    ) {
        Tile tile = room.getTile(targetVec);

        if (tile.getType()
                .equals(TileType.EMPTY)) {
            room.addCharacter(character);
            room.setCharacterPosition(character.getUuid(), targetVec);
            tile.setCharacter(character.getUuid());
            if (character.getType() == CharacterType.NPC) room.setNpcCount(room.getNpcCount() + 1);
            if (character.getType() == CharacterType.PC) room.setPlayerCount(
                    room.getPlayerCount() + 1);
            System.out.println("Spawned " + character);
        }
    }

    private Vector2D<Integer> getValidSpawn(Room room) {
        List<Vector2D<Integer>> available = new ArrayList<>();
        Matrix<Tile> tiles = room.getTiles();

        for (int x = 0; x < tiles.getWidth(); x++) {
            for (int y = 0; y < tiles.getHeight(); y++) {
                if (tiles.get(x, y)
                         .getType()
                         .equals(TileType.EMPTY)) {
                    available.add(new Vector2D<>(x, y));
                }
            }
        }

        if (available.isEmpty()) return null;
        return available.get(random.nextInt(available.size()));
    }

    public void populateRoom(Room room, List<PlayerCharacter> playerCharacters) {
        Map<CharacterDifficulty, Integer> spawnCounts = SPAWN_TABLE.get(room.getRoomTier());

        for (Map.Entry<CharacterDifficulty, Integer> entry : spawnCounts.entrySet()) {
            List<CharacterTemplateEntity> pool = characterTemplateRepository.findByDifficulty(entry.getKey());

            for (int i = 0; i < entry.getValue(); i++) {
                if (pool.isEmpty()) continue;

                CharacterTemplateEntity template = pool.get(random.nextInt(pool.size()));

                createNPC(template.getTemplateId()).ifPresent(npc -> {
                    Vector2D<Integer> spawn = getValidSpawn(room);
                    if (spawn == null) {
                        System.out.println("Room is full, cannot spawn NPC.");
                        return;
                    }
                    spawnCharacter(room, npc, spawn);
                });
            }
        }

        for (PlayerCharacter playerCharacter : playerCharacters) {
            Vector2D<Integer> spawn = getValidSpawn(room);
            if (spawn == null) {
                System.out.println("Room is full, cannot spawn player.");
                continue;
            }
            spawnCharacter(room, playerCharacter, spawn);
        }

        room.setRound(new Round(room.getCharacters().keySet(), true));
    }
}
