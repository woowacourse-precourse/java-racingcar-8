package racingcar.domain;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import racingcar.validate.NameValidate;

public class RacingCars {
    private final List<Car> cars;

    public RacingCars(List<String> names) {
        NameValidate.uniqueCheck(names);
        this.cars = new LinkedList<>();
        for (String name : names) {
            Car car = new Car(name);
            cars.add(car);
        }
    }

    public void moveAll(MoveStrategy strategy) {
        for (Car car : cars) {
            car.move(strategy);
        }
    }

    public List<String> findWinners() {
        int max = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getPosition() == max)
                .map(Car::getName)
                .toList();
    }
}

