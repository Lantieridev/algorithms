package ar.edu.utn.frc.tup.algorithms.windowscore;

public record ScoreBreakdown(int base, boolean consecutiveTagsBonus, boolean closingPeakBonus) {

    private static final int CONSECUTIVE_TAGS_BONUS = 5;
    private static final int CLOSING_PEAK_BONUS = 3;

    public int total() {
        int total = base;
        if (consecutiveTagsBonus) {
            total += CONSECUTIVE_TAGS_BONUS;
        }
        if (closingPeakBonus) {
            total += CLOSING_PEAK_BONUS;
        }
        return total;
    }
}
