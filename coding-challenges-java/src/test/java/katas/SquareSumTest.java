package katas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SquareSumTest {
    @Test
    void sumaCuadrados() {
        assertEquals(9, SquareSum.squareSum(new int[] { 1, 2, 2 }));
    }

    @Test
    void arregloVacioDevuelveCero() {
        assertEquals(0, SquareSum.squareSum(new int[] {}));
    }
}