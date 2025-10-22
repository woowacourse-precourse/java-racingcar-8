package racingcar.model;

import java.util.Arrays;
import java.util.List;

public class CarFactory {
    public static List<Car> create(RacingRequest request) {
        String carNames = request.carNames();
        String[] carNameArray = carNames.split(",");

        return Arrays.stream(carNameArray).map(Car::new).toList();
    }
}
