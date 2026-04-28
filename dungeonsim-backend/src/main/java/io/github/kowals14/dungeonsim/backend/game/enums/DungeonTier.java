package io.github.kowals14.dungeonsim.backend.game.enums;

import java.util.Map;
import java.util.Random;

public enum DungeonTier {
    NOVICE(3, 5, Map.of(RoomTier.EASY, 80, RoomTier.MEDIUM, 20)),
    APPRENTICE(5, 7, Map.of(RoomTier.EASY, 50, RoomTier.MEDIUM, 40, RoomTier.HARD, 10)),
    VETERAN(
            7,
            10,
            Map.of(RoomTier.EASY, 20, RoomTier.MEDIUM, 50, RoomTier.HARD, 25, RoomTier.ELITE, 5)
    ),
    MASTER(10, 13, Map.of(RoomTier.MEDIUM, 20, RoomTier.HARD, 50, RoomTier.ELITE, 30)),
    LEGENDARY(13, 16, Map.of(RoomTier.HARD, 20, RoomTier.ELITE, 50, RoomTier.BOSS, 30));

    private final int minRooms;
    private final int maxRooms;
    private final Map<RoomTier, Integer> roomWeights;

    DungeonTier(
            int minRooms,
            int maxRooms,
            Map<RoomTier, Integer> roomWeights
    ) {
        this.minRooms = minRooms;
        this.maxRooms = maxRooms;
        this.roomWeights = roomWeights;
    }

    public int getMinRooms() { return minRooms; }

    public int getMaxRooms() { return maxRooms; }

    public Map<RoomTier, Integer> getRoomWeights() { return roomWeights; }

    public int getRandomRoomCount(Random random) {
        return random.nextInt(maxRooms - minRooms + 1) + minRooms;
    }

    public RoomTier getRandomRoomTier(Random random) {
        int total = roomWeights.values()
                               .stream()
                               .mapToInt(Integer::intValue)
                               .sum();
        int roll = random.nextInt(total);
        int cumulative = 0;
        for (Map.Entry<RoomTier, Integer> entry : roomWeights.entrySet()) {
            cumulative += entry.getValue();
            if (roll < cumulative) return entry.getKey();
        }
        return roomWeights.keySet()
                          .iterator()
                          .next();
    }
}