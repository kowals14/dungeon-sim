package io.github.kowals14.dungeonsim.backend.game.enums;

public enum CharacterTier {
    PLAYER(-1.7),
    EASY(-0.09),
    MEDIUM(-0.02),
    HARD(0.26),
    BOSS(1.02);

    // lambda value used in determining spawn weights
    private double lambda;

    CharacterTier(double lambda) { this.lambda = lambda; }

    public double getLambda() { return lambda; }
}