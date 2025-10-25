package racingcar.hexagon.application;

import racingcar.hexagon.domain.Names;
import racingcar.hexagon.domain.Rounds;

public record RaceInitialization(
        Names names,
        Rounds rounds
) {
}
