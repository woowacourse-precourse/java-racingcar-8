package racingcar.model;

import java.util.ArrayList;
import java.util.List;

public class Cars {

    private final List<Car> cars = new ArrayList<>();

    public Cars(final String[] carNames) {
        for (final String carName : carNames) {
            cars.add(new Car(carName));
        }
    }

    public void move() {
        for (final Car car : cars) {
            car.move();
        }
    }

}
