package racingcar;

import java.util.List;

public class CarService {

    RandomNumbers randomNumbers = new RandomNumbers();

    public void moveCars(Cars cars) {
        for (Car car : cars.getCars()) {
            car.moveIfPossible(randomNumbers
                    .getRandomNumber());
        }
    }
}
