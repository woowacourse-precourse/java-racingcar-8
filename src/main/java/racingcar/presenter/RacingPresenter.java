package racingcar.presenter;

import racingcar.domain.Car;

import java.util.List;
import java.util.stream.Collectors;

public class RacingPresenter {
    private static final String SYMBOL_MOVEMENT = "-";

    public String formatProgressLine(Car car) {
        return car.getName() + " : " + SYMBOL_MOVEMENT.repeat(car.getDistance());
    }

    public String formatWinnersNames(List<Car> winners) {
        return winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));
    }
}
