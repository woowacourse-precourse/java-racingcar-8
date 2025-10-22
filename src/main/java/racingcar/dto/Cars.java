package racingcar.dto;

import java.util.List;
import racingcar.model.Car;

public class Cars {

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = List.copyOf(cars);
    }
}
