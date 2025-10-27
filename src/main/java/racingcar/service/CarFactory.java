package racingcar.service;

import java.util.Arrays;
import java.util.List;
import racingcar.controller.dto.RacingRequest;
import racingcar.domain.Car;
import racingcar.domain.Delimiter;

public class CarFactory {
    public static List<Car> createCars(RacingRequest request) {
        String carNames = request.carNames();
        String[] carNameArray = carNames.split(Delimiter.SYMBOL);

        return Arrays.stream(carNameArray)
                .map(Car::new)
                .toList();
    }
}
