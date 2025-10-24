package racingcar.domain;

import java.util.List;

public class Cars {

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public void tryToMoveForEach() {
        cars.forEach(Car::tryToMove);
    }

    @Override
    public String toString() {
        return "";
    }
}
