package racingcar.domain;

import racingcar.constants.ExceptionMessage;
import racingcar.domain.strategy.MoveStrategy;

public class RacingCar {
    private static final int DEFAULT_DISTANCE = 0;
    private static final int MOVE_DISTANCE = 1;
    private final RacingCarName name;
    private int distance;

    private RacingCar(String name, int distance) {
        validateIsNegativeValue(distance);
        this.name = RacingCarName.from(name);
        this.distance = distance;
    }

    public static RacingCar from(String name) {
        return new RacingCar(name, DEFAULT_DISTANCE);
    }

    public static RacingCar withDistance(String name, int distance) {
        return new RacingCar(name, distance);
    }

    public void move(MoveStrategy strategy) {
        if (strategy.shouldMove()) {
            distance += MOVE_DISTANCE;
        }
    }

    public RacingCarName showCarName() {
        return name;
    }

    public int showMoveDistance() {
        return distance;
    }

    private void validateIsNegativeValue(int distance) {
        if (distance < DEFAULT_DISTANCE) {
            throw new IllegalArgumentException(ExceptionMessage.CAR_DISTANCE_CANNOT_BE_NEGATIVE.getMessage());
        }
    }
}
