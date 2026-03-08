package io.github.kowals14.dungeonsim.backend.game.utility;

public class Vector2D {
    private final int x;
    private final int y;

    public Vector2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Vector2D add(Vector2D other) {
        return new Vector2D(x + other.x, y + other.y);
    }

    public Vector2D subtract(Vector2D other) {
        return new Vector2D(x - other.x, y - other.y);
    }

    public Vector2D scale(int scalar) {
        return new Vector2D(x * scalar, y * scalar);
    }

    public double distance(Vector2D other) {
        int dx = x - other.x;
        int dy = y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "{" + x + ", " + y + "}";
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
