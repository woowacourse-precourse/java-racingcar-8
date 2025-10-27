package racingcar.domain;

import java.util.function.Consumer;

public class Race {
    private final Cars cars;
    private final int tries;
    private final MoveStrategy strategy;

    public Race(Cars cars, int tries, MoveStrategy strategy) {
        if (tries <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1회 이상이어야 합니다.");
        }
        this.cars = cars;
        this.tries = tries;
        this.strategy = strategy;
    }

    public void playEachRound(Consumer<Cars> afterRound) {
        for (int i = 0; i < tries; i++) {
            cars.raceRound(strategy);
            afterRound.accept(cars);
        }
    }

    public java.util.List<String> winners() {
        return cars.winners();
    }
}