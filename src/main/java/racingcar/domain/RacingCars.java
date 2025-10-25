package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.strategy.MoveStrategy;

public class RacingCars {

    /**
     * 경주에 참여하는 모든 자동차들
     */
    private final List<Car> cars;

    public RacingCars(List<String> names, MoveStrategy moveStrategy) {
        this.cars = names.stream()
                .map(name -> new Car(name, moveStrategy))
                .toList();
    }

    public void moveAll() {
        cars.forEach(Car::move);
    }

    public List<String> findWinners() {
        Car farthest = findFarthestCar();
        return cars.stream()
                .filter(car -> car.isSamePositionAs(farthest))
                .map(Car::getName)
                .toList();
    }

    private Car findFarthestCar() {
        return cars.stream()
                .reduce(Car::fartherCar)
                .orElseThrow();
    }

    @Override
    public String toString() {
        return cars.stream()
                .map(Car::toString)
                .collect(Collectors.joining("\n"));
    }
}
