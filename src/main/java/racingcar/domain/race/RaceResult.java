package racingcar.domain.race;

import racingcar.domain.car.Name;

import java.util.List;

public record RaceResult(List<List<Snapshot>> snapshots, List<Name> winners) {
}
