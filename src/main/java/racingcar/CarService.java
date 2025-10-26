package racingcar;

import java.util.List;

public class CarService {

    RandomNumbers randomNumbers = new RandomNumbers();

    public void moveCars(List<Car> cars) {
        int size = cars.size();
        for (Car car : cars) {
            car.moveIfPossible(randomNumbers
                    .getRandomNumber());
        }
    }
}
