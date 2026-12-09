package ar.edu.utn.frc.tup.algorithms.islands;

/**
 * Deterministic operation counter for empirically verifying Big-O time complexity bounds.
 */
public class OperationCounter {
    private long count;

    public void increment() {
        count++;
    }

    public long getCount() {
        return count;
    }

    public void reset() {
        count = 0;
    }
}
