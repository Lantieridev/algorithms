package ar.edu.utn.frc.tup.algorithms.windowscore;

import java.util.List;

public final class MaxScoreWindowFinder {

    private static final int MIN_LENGTH = 3;
    private static final int MAX_LENGTH = 5;

    private final int maxWeight;

    public MaxScoreWindowFinder(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public WindowResult findBest(List<Signal> signals) {
        if (signals == null || signals.size() < MIN_LENGTH) {
            return WindowResult.none();
        }

        WindowResult best = WindowResult.none();

        // Window length is bounded (3-5), so this nested loop is O(n) overall,
        // not O(n^2) - each of the 3 lengths still does a single linear pass.
        for (int length = MIN_LENGTH; length <= MAX_LENGTH; length++) {
            for (int start = 0; start + length <= signals.size(); start++) {
                List<Signal> window = signals.subList(start, start + length);
                if (!isValid(window)) {
                    continue;
                }
                ScoreBreakdown score = score(window);
                if (score.total() > best.score().total()) {
                    best = new WindowResult(window, score);
                }
            }
        }

        return best;
    }

    private boolean isValid(List<Signal> window) {
        int totalWeight = 0;

        for (int i = 0; i < window.size(); i++) {
            Signal current = window.get(i);
            totalWeight += current.weight();

            if (i > 0) {
                Signal previous = window.get(i - 1);
                if (current.tag() <= previous.tag()) {
                    return false;
                }
                if (!previous.direction().isNextClockwise(current.direction())) {
                    return false;
                }
            }
        }

        return totalWeight <= maxWeight;
    }

    private ScoreBreakdown score(List<Signal> window) {
        int base = 0;
        boolean consecutiveTags = true;

        for (int i = 0; i < window.size(); i++) {
            base += window.get(i).weight();
            if (i > 0 && window.get(i).tag() - window.get(i - 1).tag() != 1) {
                consecutiveTags = false;
            }
        }

        int lastWeight = window.get(window.size() - 1).weight();
        boolean closingPeak = true;
        for (int i = 0; i < window.size() - 1; i++) {
            if (lastWeight <= window.get(i).weight()) {
                closingPeak = false;
                break;
            }
        }

        return new ScoreBreakdown(base, consecutiveTags, closingPeak);
    }
}
