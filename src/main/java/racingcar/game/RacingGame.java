package racingcar.game;

import java.util.List;
import java.util.function.Consumer;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.strategy.MoveStrategy;

public final class RacingGame {

    private final Cars cars;
    private final MoveStrategy strategy;

    public RacingGame(Cars cars, MoveStrategy strategy) {
        this.cars = cars;
        this.strategy = strategy;
    }

    public void race(int attempts, Consumer<List<Car>> afterEachRound) {
        if (attempts < 0) {
            throw new IllegalArgumentException("attempts must be >= 0");
        }
        for (int i = 0; i < attempts; i++) {
            for (Car car : cars.asList()) {
                car.moveIf(strategy.movable());
            }
            if (afterEachRound != null) {
                afterEachRound.accept(cars.asList());
            }
        }
    }

    public List<String> winners() {
        return cars.winnerNames();
    }
}
