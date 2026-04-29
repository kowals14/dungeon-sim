package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.*;
import io.github.kowals14.dungeonsim.backend.game.entity.Character;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterDifficulty;
import io.github.kowals14.dungeonsim.backend.game.enums.RoomTier;
import io.github.kowals14.dungeonsim.backend.game.mapper.CharacterMapper;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.backend.game.repository.CharacterRepository;
import io.github.kowals14.dungeonsim.backend.game.repository.CharacterTemplateRepository;
import io.github.kowals14.dungeonsim.backend.game.repository.RoomRepository;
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

    private final RoomRepository roomRepository;
    private final CharacterMapper characterMapper;
    private final CharacterRepository characterRepository;
    private final CharacterTemplateRepository characterTemplateRepository;
    private final Random random = new Random();

    public SpawnerService(
            RoomRepository roomRepository,
            CharacterMapper characterMapper,
            CharacterRepository characterRepository,
            CharacterTemplateRepository characterTemplateRepository
    ) {
        this.roomRepository = roomRepository;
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
            System.out.println("Spawned " + character + "at " + targetVec);
        }
    }

    private List<Double> computeWeights(
            List<Integer> yPoints,
            double lambda,
            int h
    ) {
        List<Double> weights = new ArrayList<>();

        for (double y : yPoints) {
            double weight = Math.exp(-lambda * (h - y));
            weights.add(weight);
        }

        double total = weights.stream()
                              .mapToDouble(w -> w)
                              .sum();


        weights.replaceAll(w -> (w / total));

        return weights;
    }

    public Integer sampleSpawnPoint(
            List<Integer> yPoints,
            List<Double> weights
    ) {
        double roll = Math.random();
        double cumulative = 0;
        for (int i = 0; i < yPoints.size(); i++) {
            cumulative += weights.get(i);
            if (roll < cumulative) {
                return yPoints.get(i);
            }
        }

        return yPoints.get(yPoints.size() - 1); // fallback
    }

    private Map<Integer, List<Vector2D<Integer>>> getAvailableTiles(Room room) {
        Map<Integer, List<Vector2D<Integer>>> availableTiles = new HashMap<>();

        for (int x = 0; x < room.getWidth(); x++) {
            for (int y = 0; y < room.getHeight(); y++) {
                if (room.getTile(new Vector2D<>(x, y))
                        .getType()
                        .equals(TileType.EMPTY)) {
                    availableTiles.computeIfAbsent(y, k -> new ArrayList<>());
                    availableTiles.get(y)
                                  .add(new Vector2D<Integer>(x, y));
                }
            }
        }

        if (availableTiles.isEmpty()) return null;
        return availableTiles;
    }

    private Vector2D<Integer> getValidSpawn(
            Room room,
            CharacterDifficulty difficulty,
            Map<Integer, List<Vector2D<Integer>>> availableTiles
    ) {
        List<Integer> yPoints = availableTiles.keySet()
                                              .stream()
                                              .toList();

        // calculate gradient values for corresponding y values in map
        List<Double> weights = computeWeights(yPoints, difficulty.getLambda(), room.getHeight());

        // roll for random weight to get coordinate pool
        List<Vector2D<Integer>> pool = availableTiles.get(sampleSpawnPoint(yPoints, weights));

        // roll for random coordinates within the pool
        Vector2D<Integer> coordinates = pool.get(random.nextInt(pool.size()));

        // update the tile map to avoid assigning two characters to the same spawn point
        List<Vector2D<Integer>> coordList = availableTiles.get(coordinates.getY());
        coordList.remove(coordinates);
        if (coordList.isEmpty()) availableTiles.remove(coordinates.getY());

        return coordinates;
    }

    public void spawnCharacters(
            Dungeon dungeon
    ) {
        Room room = dungeon.getRoom();
        Map<CharacterDifficulty, Integer> spawnCounts = SPAWN_TABLE.get(room.getRoomTier());

        Map<Integer, List<Vector2D<Integer>>> availableTiles = getAvailableTiles(room);

        if (availableTiles != null) {
            for (Map.Entry<CharacterDifficulty, Integer> entry : spawnCounts.entrySet()) {
                List<CharacterTemplate> pool =
                        characterTemplateRepository.findByDifficulty(entry.getKey());

                for (int i = 0; i < entry.getValue(); i++) {
                    if (pool.isEmpty()) continue;

                    CharacterTemplate template = pool.get(random.nextInt(pool.size()));

                    createNPC(template.getUuid()).ifPresent(npc -> {
                        spawnCharacter(
                                room,
                                npc,
                                getValidSpawn(room, template.getDifficulty(), availableTiles)
                        );
                    });
                }
            }

            spawnCharacter(
                    room,
                    dungeon.getPlayer()
                           .getCharacter(),
                    getValidSpawn(room, CharacterDifficulty.PLAYER, availableTiles)
            );

            Round round = new Round(dungeon.getRoom()
                                           .getRoomPopulation()
                                           .getCharacters()
                                           .keySet());
            round.shuffle();

            dungeon.setRound(round);
        }
    }
}
