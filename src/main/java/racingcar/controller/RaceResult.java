package racingcar.controller;

import java.util.List;

public final class RaceResult {
    // Constants

    // Fields
    private final List<RacingGame.LapSnapshotGroup> timeline;
    private final List<String> winners;

    // Public constructor
    public RaceResult(List<RacingGame.LapSnapshotGroup> providedTimeline,
                      List<String> providedWinners) {
        this.timeline = List.copyOf(providedTimeline);
        this.winners = List.copyOf(providedWinners);
    }

    // Public methods
    public List<RacingGame.LapSnapshotGroup> getTimeline() {
        return timeline;
    }

    public List<String> getWinners() {
        return winners;
    }
}
