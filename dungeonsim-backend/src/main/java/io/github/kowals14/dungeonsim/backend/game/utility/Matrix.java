package io.github.kowals14.dungeonsim.backend.game.utility;


import jakarta.persistence.Embeddable;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

@Embeddable
public class Matrix<T> implements Iterable<T> {
    private int width;
    private int height;

    private Object[][] matrix;

    public Matrix(
            int width,
            int height
    ) {
        this.width = width;
        this.height = height;
        this.matrix = new Object[width][height];
    }

    public Matrix(
            int width,
            int height,
            T[][] matrix
    ) {
        this.width = width;
        this.height = height;
        this.matrix = matrix;
    }

    public Matrix() {
        this.width = 0;
        this.height = 0;
        this.matrix = new Object[width][height];
    }

    public T get(
            int x,
            int y
    ) {
        assert (x >= 0 && x < width && y >= 0 && y < height);
        return (T) matrix[x][y];
    }

    public void set(
            int x,
            int y,
            T obj
    ) {
        assert (x >= 0 && x < width && y >= 0 && y < height);
        matrix[x][y] = obj;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public T[][] getMatrix() {
        return (T[][]) matrix;
    }

    public void setMatrix(
            int width,
            int height,
            T[][] matrix
    ) {
        this.width = width;
        this.height = height;
        this.matrix = matrix;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append("{");
        for (int i = 0; i < width; i++) {
            stringBuilder.append("\n\t{ ");
            for (int j = 0; j < height; j++) {

                if (matrix[i][j] == null) {
                    stringBuilder.append("null");
                } else {
                    stringBuilder.append(matrix[i][j].toString());
                }

                if (j != height - 1) {
                    stringBuilder.append(", ");
                }
            }
            stringBuilder.append(" }");
        }
        stringBuilder.append("\n}");

        return stringBuilder.toString();
    }

    @Override
    public Iterator<T> iterator() {
        return null;
    }

    @Override
    public void forEach(Consumer<? super T> action) {
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                T t = (T) this.matrix[i][j];
                action.accept(t);
            }

        }
    }

    @Override
    public Spliterator<T> spliterator() {
        return Iterable.super.spliterator();
    }
}

