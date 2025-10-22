package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingCarFactory {

    public List<Car> initializeCars(String[] carNames) {
        List<Car> cars = new ArrayList<>();
        for (String carName : carNames) {
            cars.add(Car.create(carName));
        }
        return cars;
    }

}
