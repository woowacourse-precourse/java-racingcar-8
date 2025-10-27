package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Race {
    private final List<Car> cars;
    private final int totalRounds;
    private final MoveStrategy strategy;
    private int played = 0;

    private Race(List<Car> cars, int totalRounds, MoveStrategy strategy) {
        validateAttempts(totalRounds);
        this.cars = cars;
        this.totalRounds = totalRounds;
        this.strategy = strategy;
    }

    public static Race of(List<String> names, int attempts, MoveStrategy strategy) {
        if (names == null || names.isEmpty()) {
            throw new IllegalArgumentException("자동차가 없습니다.");
        }
        List<Car> carsToRace = new ArrayList<>();
        for (String carName : names) {
            carsToRace.add(Car.of(carName));
        }
        return new Race(Collections.unmodifiableList(carsToRace), attempts, strategy);
    }

    public boolean hasNextRound() {
        return played < totalRounds;
    }

    public void playOneRound() {
        for (Car car : cars) {
            car.moveIf(strategy);
        }
        played += 1;
    }

    public List<String> snapshot() {
        List<String> roundSnapshots = new ArrayList<>();
        for (Car car : cars) {
            roundSnapshots.add(car.snapshot());
        }
        return roundSnapshots;
    }

    public List<String> winners() {
        int farthestPosition = maxPosition();
        List<String> winningNames = new ArrayList<>();
        for (Car car : cars) {
            if (car.position() == farthestPosition) {
                winningNames.add(car.name());
            }
        }
        return winningNames;
    }

    private int maxPosition() {
        int max = 0;
        for (Car car : cars) {
            if (car.position() > max) {
                max = car.position();
            }
        }
        return max;
    }

    private void validateAttempts(int attempts) {
        if (attempts <= 0) {
            throw new IllegalArgumentException("시도 횟수는 양의 정수여야 합니다.");
        }
    }
}