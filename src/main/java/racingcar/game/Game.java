package racingcar.game;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.RandomMoveStrategy;
import racingcar.util.Validations;
import racingcar.view.OutputView;

import java.util.List;
import java.util.stream.Collectors;

public class Game {

    private final Cars cars;

    private Game(Cars cars) {
        this.cars = cars;
    }

    public static Game prepare(List<String> names) {
        Validations.validateNames(names);
        var carList = names.stream()
                .map(Car::new)
                .collect(Collectors.toList());
        return new Game(new Cars(carList));
    }

    public RaceResult race(int attempts) {
        Validations.validateAttempts(attempts);
        var strategy = new RandomMoveStrategy();

        for (int i = 0; i < attempts; i++) {
            cars.moveAll(strategy);
            OutputView.printRound(cars.all());
        }
        return new RaceResult(cars.winners());
    }

    public record RaceResult(List<String> winners) {}
}
