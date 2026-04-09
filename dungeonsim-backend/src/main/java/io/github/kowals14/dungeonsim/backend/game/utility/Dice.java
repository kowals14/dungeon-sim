package io.github.kowals14.dungeonsim.backend.game.utility;

import org.springframework.stereotype.Component;

import java.util.Random;

public class Dice {
    private final Random random = new Random();
    private final int sides;

    public Dice(int sides) {
        this.sides = sides;
    }

    public int roll() {
        return random.nextInt(sides) + 1;
    }

    public int getSides() {
        return sides;
    }
}