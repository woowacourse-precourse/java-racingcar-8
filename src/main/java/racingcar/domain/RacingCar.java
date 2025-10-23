package racingcar.domain;

import racingcar.constants.ExceptionMessage;
import racingcar.domain.strategy.MoveStrategy;

public class RacingCar {
    private final RacingCarName name;
    private int distance;

    private RacingCar(RacingCarName name, int distance) {
        validateIsNegativeValue(distance);
        this.name = name;
        this.distance = distance;
    }

    public static RacingCar from(String name) {
        RacingCarName racingCarName = RacingCarName.from(name);
        return new RacingCar(racingCarName, 0);
    }

    public static RacingCar withDistance(String name, int distance) {
        RacingCarName racingCarName = RacingCarName.from(name);
        return new RacingCar(racingCarName, distance);
    }

    public void move(MoveStrategy strategy) {
        if (strategy.shouldMove()) {
            distance += 1;
        }
    }

    public RacingCarName showCarName() {
        return name;
    }

    public int showMoveDistance() {
        return distance;
    }

    private void validateIsNegativeValue(int distance) {
        if (distance < 0) {
            throw new IllegalArgumentException(ExceptionMessage.CAR_DISTANCE_CANNOT_BE_NEGATIVE.getMessage());
        }
    }
}
