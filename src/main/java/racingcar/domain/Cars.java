package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;

public class Cars {

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = List.copyOf(cars); // 불변 List로 보관
    }

    public List<Car> all() {
        return cars;
    }

    public void moveAll(MoveStrategy strategy) {
        cars.forEach(car -> car.moveIf(strategy));
    }

    public List<String> winners() {
        int max = cars.stream()
                .mapToInt(Car::position)
                .max()
                .orElse(0);
        return cars.stream()
                .filter(car -> car.position() == max)
                .map(Car::name)
                .collect(Collectors.toList());
    }
}
