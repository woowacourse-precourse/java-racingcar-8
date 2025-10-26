package racingcar.domain.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.policy.MoveStrategy;
import racingcar.util.Validator;

public class Cars {

    private final List<Car> cars;

    public Cars(List<String> names) {
        Validator.validateNames(names);
        this.cars = createCars(names);
    }

    private List<Car> createCars(List<String> names) {
        List<Car> list = new ArrayList<>();
        for (String name : names) {
            list.add(new Car(name));
        }
        return list;
    }

    public List<Car> asUnmodifiableList() {
        return Collections.unmodifiableList(cars);
    }

    public void moveAll(MoveStrategy strategy) {
        Validator.validateStrategy(strategy);
        cars.forEach(car -> car.moveIf(strategy.canMove(car)));
    }

    public List<String> winners() {
        int max = cars.stream().mapToInt(Car::getPosition).max().orElse(0);
        return cars.stream()
            .filter(car -> car.getPosition() == max)
            .map(Car::getName)
            .collect(Collectors.toList());
    }
}
