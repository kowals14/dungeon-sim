package io.github.kowals14.dungeonsim.backend.game.enums;

import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;

import java.util.Random;

public enum RoomTier {
    TUTORIAL(4, 6, 4, 6),
    EASY(5, 8, 5, 8),
    MEDIUM(6, 10, 6, 10),
    HARD(8, 12, 8, 12),
    ELITE(10, 14, 10, 14),
    BOSS(12, 16, 12, 16);

    private final int minWidth, maxWidth, minHeight, maxHeight;

    RoomTier(
            int minWidth,
            int maxWidth,
            int minHeight,
            int maxHeight
    ) {
        this.minWidth = minWidth;
        this.maxWidth = maxWidth;
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
    }

    public Vector2D<Integer> getRoomSize(Random random) {
        return new Vector2D<>(
                random.nextInt(minWidth, maxWidth),
                random.nextInt(minHeight, maxHeight)
        );
    }
}