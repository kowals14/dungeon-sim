package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.*;
import io.github.kowals14.dungeonsim.backend.game.entity.Character;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterDifficulty;
import io.github.kowals14.dungeonsim.backend.game.enums.RoomTier;
import io.github.kowals14.dungeonsim.backend.game.mapper.CharacterMapper;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.backend.game.repository.CharacterRepository;
import io.github.kowals14.dungeonsim.backend.game.repository.CharacterTemplateRepository;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.TileType;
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
        CharacterTemplate characterTemplate = characterTemplateRepository.findById(uuid)
                                                                         .orElse(null);

        if (characterTemplate != null) {
            NonPlayableCharacter nonPlayableCharacter = new NonPlayableCharacter(
                    characterTemplate.getName(),
                    characterTemplate.getCharacterBase(),
                    characterTemplate.getWeaponEntity(),
                    CharacterStatus.ALIVE
            );

            characterRepository.save(nonPlayableCharacter);

            return Optional.of(nonPlayableCharacter);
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
            room.getRoomPopulation()
                .addCharacter(character, targetVec);
            tile.setCharacter(character.getUuid());
            System.out.println("Spawned " + character);
        }
    }

    private Vector2D<Integer> getValidSpawn(Room room) {
        List<Vector2D<Integer>> available = new ArrayList<>();
        List<Tile> tiles = room.getTiles();

        for (int x = 0; x < room.getWidth(); x++) {
            for (int y = 0; y < room.getHeight(); y++) {
                if (room.getTile(new Vector2D<>(x, y))
                        .getType()
                        .equals(TileType.EMPTY)) {
                    available.add(new Vector2D<>(x, y));
                }
            }
        }

        if (available.isEmpty()) return null;
        return available.get(random.nextInt(available.size()));
    }

    public void spawnCharacters(
            Dungeon dungeon
    ) {
        Room room = dungeon.getRoom();
        Map<CharacterDifficulty, Integer> spawnCounts = SPAWN_TABLE.get(room.getRoomTier());

        for (Map.Entry<CharacterDifficulty, Integer> entry : spawnCounts.entrySet()) {
            List<CharacterTemplate> pool =
                    characterTemplateRepository.findByDifficulty(entry.getKey());

            for (int i = 0; i < entry.getValue(); i++) {
                if (pool.isEmpty()) continue;

                CharacterTemplate template = pool.get(random.nextInt(pool.size()));

                createNPC(template.getUuid()).ifPresent(npc -> {
                    Vector2D<Integer> spawn = getValidSpawn(room);
                    if (spawn == null) {
                        System.out.println("Room is full, cannot spawn NPC.");
                        return;
                    }
                    spawnCharacter(room, npc, spawn);
                });
            }
        }

        spawnCharacter(room,
                       dungeon.getPlayer()
                              .getCharacter(),
                       getValidSpawn(room)
        );

        Round round = new Round(dungeon.getRoom()
                                       .getRoomPopulation()
                                       .getCharacters()
                                       .keySet());
        round.shuffle();

        dungeon.setRound(round);
    }
}
