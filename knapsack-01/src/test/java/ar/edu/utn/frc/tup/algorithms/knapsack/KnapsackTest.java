package ar.edu.utn.frc.tup.algorithms.knapsack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class KnapsackTest {

    @Test
    void solvesClassicKnapsackInstance() {
        Knapsack knapsack = new Knapsack();
        int[] weights = {1, 3, 4, 5};
        int[] values = {1, 4, 5, 7};
        assertEquals(9, knapsack.maxValue(weights, values, 7));
    }

    @Test
    void returnsZeroForEmptyItemsOrZeroCapacity() {
        Knapsack knapsack = new Knapsack();
        assertEquals(0, knapsack.maxValue(new int[]{}, new int[]{}, 10));
        assertEquals(0, knapsack.maxValue(new int[]{2, 3}, new int[]{4, 5}, 0));
    }

    @Test
    void rejectsInvalidInputs() {
        Knapsack knapsack = new Knapsack();
        assertThrows(IllegalArgumentException.class, () -> knapsack.maxValue(null, new int[]{}, 5));
        assertThrows(IllegalArgumentException.class, () -> knapsack.maxValue(new int[]{}, null, 5));
        assertThrows(IllegalArgumentException.class, () -> knapsack.maxValue(new int[]{1}, new int[]{1, 2}, 5));
        assertThrows(IllegalArgumentException.class, () -> knapsack.maxValue(new int[]{1}, new int[]{1}, -1));
        assertThrows(IllegalArgumentException.class, () -> knapsack.maxValue(new int[]{-1}, new int[]{1}, 5));
        assertThrows(IllegalArgumentException.class, () -> knapsack.maxValue(new int[]{1}, new int[]{-1}, 5));
    }
}
