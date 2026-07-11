package ar.edu.utn.frc.tup.algorithms.windowscore;

import org.junit.jupiter.api.Test;

import java.util.List;

import static ar.edu.utn.frc.tup.algorithms.windowscore.Direction.EAST;
import static ar.edu.utn.frc.tup.algorithms.windowscore.Direction.NORTH;
import static ar.edu.utn.frc.tup.algorithms.windowscore.Direction.SOUTH;
import static ar.edu.utn.frc.tup.algorithms.windowscore.Direction.WEST;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MaxScoreWindowFinderTest {

    private Signal signal(int id, char tag, Direction direction, int weight) {
        return new Signal(id, tag, direction, weight);
    }

    @Test
    void returnsNoneForNullInput() {
        WindowResult result = new MaxScoreWindowFinder(100).findBest(null);
        assertNull(result.window());
        assertEquals(0, result.score().total());
    }

    @Test
    void returnsNoneWhenFewerThanThreeSignals() {
        List<Signal> signals = List.of(
            signal(1, 'A', NORTH, 5),
            signal(2, 'B', EAST, 3)
        );
        assertNull(new MaxScoreWindowFinder(100).findBest(signals).window());
    }

    @Test
    void returnsNoneWhenNoWindowRespectsDirectionRotation() {
        List<Signal> signals = List.of(
            signal(1, 'A', NORTH, 1),
            signal(2, 'B', NORTH, 1),
            signal(3, 'C', NORTH, 1)
        );
        assertNull(new MaxScoreWindowFinder(100).findBest(signals).window());
    }

    @Test
    void returnsNoneWhenEveryWindowExceedsMaxWeight() {
        List<Signal> signals = List.of(
            signal(1, 'A', NORTH, 5),
            signal(2, 'B', EAST, 5),
            signal(3, 'C', SOUTH, 5)
        );
        assertNull(new MaxScoreWindowFinder(1).findBest(signals).window());
    }

    @Test
    void skipsWindowsWithNonIncreasingTags() {
        List<Signal> signals = List.of(
            signal(1, 'A', NORTH, 1),
            signal(2, 'A', EAST, 1),
            signal(3, 'B', SOUTH, 1),
            signal(4, 'C', WEST, 1)
        );
        WindowResult result = new MaxScoreWindowFinder(100).findBest(signals);
        assertEquals(3, result.window().size());
        assertEquals('A', result.window().get(0).tag());
    }

    @Test
    void awardsBothBonusesForConsecutiveTagsAndClosingPeak() {
        List<Signal> signals = List.of(
            signal(1, 'A', NORTH, 5),
            signal(2, 'B', EAST, 3),
            signal(3, 'C', SOUTH, 7)
        );
        WindowResult result = new MaxScoreWindowFinder(20).findBest(signals);

        assertTrue(result.score().consecutiveTagsBonus());
        assertTrue(result.score().closingPeakBonus());
        assertEquals(15, result.score().base());
        assertEquals(23, result.score().total());
    }

    @Test
    void awardsOnlyConsecutiveTagsBonusWhenLastIsNotAPeak() {
        List<Signal> signals = List.of(
            signal(1, 'A', NORTH, 5),
            signal(2, 'B', EAST, 9),
            signal(3, 'C', SOUTH, 3)
        );
        WindowResult result = new MaxScoreWindowFinder(20).findBest(signals);

        assertTrue(result.score().consecutiveTagsBonus());
        assertFalse(result.score().closingPeakBonus());
        assertEquals(22, result.score().total());
    }

    @Test
    void awardsOnlyClosingPeakBonusWhenTagsHaveAGap() {
        List<Signal> signals = List.of(
            signal(1, 'A', NORTH, 2),
            signal(2, 'C', EAST, 3),
            signal(3, 'D', SOUTH, 9)
        );
        WindowResult result = new MaxScoreWindowFinder(20).findBest(signals);

        assertFalse(result.score().consecutiveTagsBonus());
        assertTrue(result.score().closingPeakBonus());
        assertEquals(14 + 3, result.score().total());
    }

    @Test
    void awardsNoBonusesWhenNeitherConditionHolds() {
        List<Signal> signals = List.of(
            signal(1, 'A', NORTH, 9),
            signal(2, 'C', EAST, 3),
            signal(3, 'D', SOUTH, 2)
        );
        WindowResult result = new MaxScoreWindowFinder(20).findBest(signals);

        assertFalse(result.score().consecutiveTagsBonus());
        assertFalse(result.score().closingPeakBonus());
        assertEquals(14, result.score().total());
    }

    @Test
    void considersWindowsUpToLengthFive() {
        List<Signal> signals = List.of(
            signal(1, 'A', NORTH, 1),
            signal(2, 'B', EAST, 1),
            signal(3, 'C', SOUTH, 1),
            signal(4, 'D', WEST, 1),
            signal(5, 'E', NORTH, 1)
        );
        WindowResult result = new MaxScoreWindowFinder(100).findBest(signals);

        assertEquals(5, result.window().size());
    }

    @Test
    void picksTheHighestScoringWindowAmongSeveralCandidates() {
        List<Signal> signals = List.of(
            signal(1, 'A', NORTH, 5),
            signal(2, 'B', EAST, 3),
            signal(3, 'C', SOUTH, 7),
            signal(4, 'D', WEST, 2),
            signal(5, 'E', NORTH, 4),
            signal(6, 'F', EAST, 6)
        );
        WindowResult result = new MaxScoreWindowFinder(100).findBest(signals);

        assertEquals(27, result.score().total());
        assertEquals('B', result.window().get(0).tag());
    }

    @Test
    void noneFactoryHasZeroScoreAndNullWindow() {
        WindowResult none = WindowResult.none();
        assertNull(none.window());
        assertEquals(0, none.score().total());
    }
}
