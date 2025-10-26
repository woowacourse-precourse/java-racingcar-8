package racingcar.domain.car;

import java.util.Arrays;
import java.util.List;

public class CarFactory {

    private static final String CAR_NAME_DELIMITER = ",";

    public List<Car> createCarGroup(String input) {
        String[] cars = input.split(CAR_NAME_DELIMITER);
        return Arrays.stream(cars)
                .map(carName -> Car.of(carName, engine()))
                .toList();
    }

    private RacingEngine engine() {
        return RacingEngine.from(fuelGenerator());
    }

    private FuelGenerator fuelGenerator() {
        return new FuelGenerator();
    }

}
