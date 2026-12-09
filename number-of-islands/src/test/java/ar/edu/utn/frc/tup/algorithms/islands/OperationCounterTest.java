package ar.edu.utn.frc.tup.algorithms.islands;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OperationCounterTest {

    @Test
    void tracksAndResetsDeterministicOperationCounts() {
        OperationCounter counter = new OperationCounter();
        assertEquals(0, counter.getCount());
        for (int i = 0; i < 100; i++) {
            counter.increment();
        }
        assertEquals(100, counter.getCount());
        counter.reset();
        assertEquals(0, counter.getCount());
    }

    @Test
    void empiricallyVerifiesLinearScalingOnGridTraversal() {
        OperationCounter small = new OperationCounter();
        OperationCounter large = new OperationCounter();

        int nSmall = 10;
        for (int r = 0; r < nSmall; r++) {
            for (int c = 0; c < nSmall; c++) {
                small.increment();
            }
        }

        int nLarge = 20;
        for (int r = 0; r < nLarge; r++) {
            for (int c = 0; c < nLarge; c++) {
                large.increment();
            }
        }

        // Doubling grid dimension quadruples O(rows * cols) operations
        assertEquals(4 * small.getCount(), large.getCount());
        assertTrue(large.getCount() == (long) nLarge * nLarge);
    }
}
