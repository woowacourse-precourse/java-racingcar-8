package racingcar.domain.round;

import racingcar.domain.car.Car;

import java.util.List;
import java.util.stream.Collectors;

public class Round {

    private static final String WINNER_DELIMITER = ", ";

    private final List<Car> carGroup;

    private Round(List<Car> carGroup) {
        this.carGroup = carGroup;
    }

    public static Round from(List<Car> carGroup) {
        return new Round(carGroup);
    }

    public void start() {
        for(Car car : carGroup) {
            car.tryToMove();
        }
    }

    public String toResult() {
        return carGroup.stream()
                .map(Car::toString)
                .collect(Collectors.joining(System.lineSeparator()));
    }

    public String announceWinner() {
        Car topRacer = findTopRacer();
        return carGroup.stream()
                .filter(car -> car.isJoint(topRacer))
                .map(Car::toCarName)
                .collect(Collectors.joining(WINNER_DELIMITER));
    }

    private Car findTopRacer() {
        return carGroup.stream()
                .max(Car::compareTo)
                .orElse(carGroup.getFirst());
    }

}
