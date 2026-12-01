package io.github.kowals14.dungeonsim.backend.game.utility;

import java.util.Objects;

public class Vector2D<T extends Number> {
    private final T x;
    private final T y;

    public Vector2D(
            T x,
            T y
    ) {
        this.x = x;
        this.y = y;
    }

    public Vector2D<Double> add(Vector2D<T> other) {
        return new Vector2D<>(
                x.doubleValue() + other.x.doubleValue(),
                              y.doubleValue() + other.y.doubleValue()
        );
    }

    public Vector2D<Double> subtract(Vector2D<T> other) {
        return new Vector2D<>(
                x.doubleValue() - other.x.doubleValue(),
                              y.doubleValue() - other.y.doubleValue()
        );
    }

    public Vector2D<Double> scale(double scalar) {
        return new Vector2D<>(x.doubleValue() * scalar, y.doubleValue() * scalar);
    }

    public double distance(Vector2D<T> other) {
        double dx = x.doubleValue() - other.x.doubleValue();
        double dy = y.doubleValue() - other.y.doubleValue();
        return Math.sqrt(dx * dx + dy * dy);
    }

    public T getX() { return x; }

    public T getY() { return y; }

    @Override
    public String toString() {
        return "{" + x + ", " + y + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Vector2D<?> other)) return false;
        return x.equals(other.x) && y.equals(other.y);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
