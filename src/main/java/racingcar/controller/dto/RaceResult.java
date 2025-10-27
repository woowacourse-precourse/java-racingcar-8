package racingcar.controller.dto;

import java.util.List;

public class RaceResult {
    private final List<RoundSnapshot> snapshots;
    private final List<String> winners;

    public RaceResult(List<RoundSnapshot> snapshots, List<String> winners) {
        this.snapshots = snapshots;
        this.winners = winners;
    }

    public List<RoundSnapshot> getSnapshots() {
        return snapshots;
    }

    public List<String> getWinners() {
        return winners;
    }
}
