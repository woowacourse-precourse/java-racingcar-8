package racingcar.domain;

import java.util.List;

public class Cars {
    List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public  void raceOnce(boolean canMove) {
        for (Car car : cars) {
            car.move(canMove);
        }
    }

    public List<Car> list() {
        return cars;
    }
}
