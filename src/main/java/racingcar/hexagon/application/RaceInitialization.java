package racingcar.hexagon.application;

import racingcar.hexagon.domain.Names;
import racingcar.hexagon.domain.Turn;

public record RaceInitialization(
        Names names,
        Turn turn
) {

    public RaceInitialization {
        if (!turn.isLeft()) {
            throw new IllegalArgumentException("적어도 하나의 차수가 있어야합니다");
        }
    }
}
