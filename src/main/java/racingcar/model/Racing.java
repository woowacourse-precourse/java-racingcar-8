package racingcar.model;

import java.util.List;
import racingcar.dto.CarDto;

public class Racing {
    private final ForwardDecider forwardDecider;
    private final Cars cars;

    public Racing(
            ForwardDecider forwardDecider,
            Cars cars
    ) {
        this.forwardDecider = forwardDecider;
        this.cars = cars;
    }

    public void progressRace() {
        for (Car car : cars) {
            tryForward(car);
        }
    }

    public List<CarDto> getCurrentResult() {
        return cars.stream()
                .map(CarDto::from)
                .toList();
    }

    public List<String> getWinnerNames() {
        int longestDistance = getLongestDistance(cars);

        return cars.stream()
                .filter(car -> car.getForwardDistance() == longestDistance)
                .map(Car::getName)
                .toList();
    }

    private void tryForward(Car car) {
        if (forwardDecider.shouldForward()) {
            car.forward();
        }
    }

    private int getLongestDistance(Cars cars) {
        return cars.stream()
                .mapToInt(Car::getForwardDistance)
                .max()
                .orElseThrow();
    }
}
