package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final int attempts;
    private final RandomMoveStrategy strategy;

    public RacingGame(Cars cars, int attempts, RandomMoveStrategy strategy) {
        this.cars = cars;
        this.attempts = attempts;
        this.strategy = strategy;
    }

    public List<RoundSnapshot> play() {
        List<RoundSnapshot> snapshots = new ArrayList<>();

        for (int i = 0; i < attempts; i++) {
            cars.moveAll(strategy);
            snapshots.add(new RoundSnapshot(cars.getCars()));
        }

        return snapshots;
    }
}
