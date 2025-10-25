package racingcar.domain;

import racingcar.domain.generator.NumberGenerator;

import java.util.ArrayList;
import java.util.List;

public class Race {

    private final Cars cars;
    private final int attemptCount;
    private final NumberGenerator numberGenerator;
    private final MoveRule moveRule;

    private final List<List<Car>> roundSnapshots = new ArrayList<>();

    public Race(
            Cars cars,
            int attemptCount,
            NumberGenerator numberGenerator,
            MoveRule moveRule
    ) {
        this.cars = cars;
        this.attemptCount = attemptCount;
        this.numberGenerator = numberGenerator;
        this.moveRule = moveRule;
    }

    public void play() {
        for (int round = 0; round < attemptCount; round++) {
            playSingleRound();
            takeSnapshot();
        }
    }

    private void playSingleRound() {
        List<Boolean> moveFlags = new ArrayList<>(cars.size());

        for (Car car : cars.getCarsView()) {
            int number = numberGenerator.next();
            boolean canMove = moveRule.canMove(number);
            moveFlags.add(canMove);
        }

        cars.advanceAll(moveFlags);
    }

    private void takeSnapshot() {
        roundSnapshots.add(cars.snapshot());
    }

    public List<List<Car>> getRoundSnapshots() {
        return roundSnapshots;
    }
}
