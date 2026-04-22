package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.model.Character;
import io.github.kowals14.dungeonsim.shared.utility.Matrix;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MatrixTest
{
    @Test
    public void testMatrixNull() {
        Matrix<Character> matrix = new Matrix<Character>(3, 3);
        System.out.println(matrix);
    }

    @Test
    public void testMatrixBob() {
//        Matrix<Character> matrix = new Matrix<Character>(3, 3);
//        for (int i = 0; i < 3; i++) {
//            for (int j = 0; j < 3; j++) {
//                matrix.set(i, j, new Character("Bob"));
//            }
//        }
//        System.out.println(matrix);
    }
}