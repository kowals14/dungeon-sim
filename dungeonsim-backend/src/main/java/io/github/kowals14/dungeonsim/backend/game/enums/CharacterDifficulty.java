package io.github.kowals14.dungeonsim.backend.game.enums;

public enum CharacterDifficulty {
    PLAYER(-2.0),
    EASY(-1.0),
    MEDIUM(-0.2),
    HARD(0.9),
    BOSS(1.8);

    // lambda value used in determining spawn weights
    private double lambda;

    CharacterDifficulty(double lambda) { this.lambda = lambda; }

    public double getLambda() { return lambda; }
}