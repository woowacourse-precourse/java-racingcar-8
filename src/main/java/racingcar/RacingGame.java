package racingcar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

public class RacingGame {
    private final List<Car> cars;
    private final NumberGenerator generator;
    private final MoveRule moveRule;

    public RacingGame(final List<Car> cars, final NumberGenerator generator, final MoveRule moveRule) {
        this.cars = new ArrayList<>(cars);
        this.generator = generator;
        this.moveRule = moveRule;
    }

    public List<Car> getCarsView() {
        return Collections.unmodifiableList(cars);
    }

    public void run(final int rounds, final Consumer<List<Car>> afterEachRound) {
        for (int i = 0; i < rounds; i++) {
            runOneRound();
            afterEachRound.accept(getCarsView());
        }
    }

    public void runOneRound() {
        for (Car car : cars) {
            final int number = generator.next();
            if (moveRule.canMove(number)) {
                car.moveForward();
            }
        }
    }

    public List<String> getWinnerNames() {
        final int max = cars.stream()
                .map(Car::getPosition)
                .max(Comparator.naturalOrder())
                .orElse(0);

        final List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == max) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}

