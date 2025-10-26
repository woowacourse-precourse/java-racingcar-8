package racingcar.model;

import java.util.List;

public class RaceResult {

    private final List<List<Player>> snapshots;
    private final List<Player> winners;

    public RaceResult(List<List<Player>> snapshots, List<Player> winners) {
        this.snapshots = snapshots;
        this.winners = winners;
    }

    public List<List<Player>> getSnapshots() {
        return snapshots;
    }

    public List<Player> getWinners() {
        return winners;
    }
}