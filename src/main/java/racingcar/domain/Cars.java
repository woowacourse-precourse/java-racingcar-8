package racingcar.domain;

import java.util.List;

public class Cars {
    private List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public void moveCars(int moveNumber) {
        for (int i = 0; i < moveNumber; i++) {
            cars.forEach(Car::move);
        }
    }

    public List<Car> getCars() {
        return cars;
    }
}