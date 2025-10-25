package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;

public class RacingWinners {

    private final List<Car> value;

    public RacingWinners(List<Car> value) {
        this.value = value;
    }

    public static RacingWinners from(Cars cars) {

        int maxPosition = cars.getValue().stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        List<Car> winners = cars.getValue().stream()
                .filter(car -> car.getPosition() == maxPosition)
                .toList();

        return new RacingWinners(winners);
    }

    public String toString() {

        return value.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));
    }

    public int getWinnerCount() {
        return value.size();
    }
}
