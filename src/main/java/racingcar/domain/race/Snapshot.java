package racingcar.domain.race;

import racingcar.domain.car.MoveCount;
import racingcar.domain.car.Name;

public record Snapshot(Name name, MoveCount moveCount) {
}
