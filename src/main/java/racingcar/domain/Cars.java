package racingcar.domain;

import java.util.List;

public class Cars {

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public void tryToMove() {
        cars.forEach(Car::move);
    }

    @Override
    public String toString() {
        return "";
    }
}
