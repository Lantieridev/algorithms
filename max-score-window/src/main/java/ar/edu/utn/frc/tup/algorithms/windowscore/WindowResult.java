package ar.edu.utn.frc.tup.algorithms.windowscore;

import java.util.List;

public record WindowResult(List<Signal> window, ScoreBreakdown score) {

    public static WindowResult none() {
        return new WindowResult(null, new ScoreBreakdown(0, false, false));
    }
}
