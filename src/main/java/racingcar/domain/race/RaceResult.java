package racingcar.domain.race;

import java.util.List;

public record RaceResult(List<List<Snapshot>> snapshots, List<String> winners) {
}
