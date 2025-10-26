package racingcar.Model;

import java.util.List;

public class Cars {
    private final List<Car> cars;
    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public List<Integer> getAllPositions() {
        return cars.stream()
            .map(Car::getCurrentPosition)
            .toList();
    }
}
