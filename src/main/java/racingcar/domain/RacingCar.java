package racingcar.domain;

import racingcar.domain.strategy.MoveStrategy;
import racingcar.domain.strategy.RandomMoveStrategy;

public class RacingCar {
    private final RacingCarName name;
    private final MoveStrategy moveStrategy;
    private int distance;

    private RacingCar(RacingCarName name, int distance, MoveStrategy strategy) {
        validateIsNegativeValue(distance);
        this.name = name;
        this.distance = distance;
        this.moveStrategy = strategy;
    }

    public static RacingCar of(String name) {
        RacingCarName racingCarName = RacingCarName.from(name);
        return new RacingCar(racingCarName, 0, new RandomMoveStrategy());
    }

    public static RacingCar from(String name, MoveStrategy strategy) {
        RacingCarName racingCarName = RacingCarName.from(name);
        return new RacingCar(racingCarName, 0, strategy);
    }

    public static RacingCar withDistance(String name, int distance, MoveStrategy strategy) {
        RacingCarName racingCarName = RacingCarName.from(name);
        return new RacingCar(racingCarName, distance, strategy);
    }

    public void move() {
        if (moveStrategy.shouldMove()) {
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
            throw new IllegalArgumentException("거리는 0 이상이어야 합니다.");
        }
    }
}
