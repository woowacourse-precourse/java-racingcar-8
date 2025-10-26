package racingcar.controller;

import java.util.List;
import racingcar.controller.RacingGame.LapSnapshotGroup;

public record RaceResult(List<LapSnapshotGroup> timeline, List<String> winners) {

    // Public constructor
    public RaceResult(List<LapSnapshotGroup> timeline,
                      List<String> winners) {
        this.timeline = List.copyOf(timeline);
        this.winners = List.copyOf(winners);
    }
}
