package racingcar.application.service;

import racingcar.application.port.inbound.CreateCarUseCase;
import racingcar.domain.car.Car;
import racingcar.domain.car.Cars;

import java.util.List;
import java.util.stream.Collectors;

public class CreateCarService implements CreateCarUseCase {

    @Override
    public Cars process(List<String> data) {
        return data.stream()
                .map(String::trim)
                .map(Car::new)
                .collect(Collectors.collectingAndThen(Collectors.toList(), Cars::new));
    }
}
