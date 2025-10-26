package racingcar.domain.car;

import java.util.Arrays;
import java.util.List;

public class CarFactory {

    public List<Car> createCarGroup(String input) {
        String[] cars = input.split(",");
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
