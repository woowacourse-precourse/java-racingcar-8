package racingcar.model;

import java.util.Arrays;
import java.util.List;

public class CarFactory {
    public static List<Car> createCars(RacingRequest request) {
        String carNames = request.carNames();
        String[] carNameArray = carNames.split(Delimiter.SYMBOL);

        return Arrays.stream(carNameArray)
                .map(Car::new)
                .toList();
    }
}
