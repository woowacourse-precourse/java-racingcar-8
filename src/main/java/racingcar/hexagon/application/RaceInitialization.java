package racingcar.hexagon.application;

import racingcar.hexagon.domain.Names;
import racingcar.hexagon.domain.Turn;

public record RaceInitialization(
        Names names,
        Turn turn
) {
}
