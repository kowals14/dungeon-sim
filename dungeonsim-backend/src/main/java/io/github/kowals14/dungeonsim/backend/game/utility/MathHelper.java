package io.github.kowals14.dungeonsim.backend.game.utility;

public class MathHelper {
    public static int clamp(
            int val,
            int min,
            int max
    ) {
        return Math.max(min, Math.min(max, val));
    }
}
