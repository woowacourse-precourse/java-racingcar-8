package racingcar.application.service;

import racingcar.application.port.inbound.CreateCarUseCase;
import racingcar.domain.car.Car;
import racingcar.domain.car.Cars;
import racingcar.interfaces.adapter.inbound.DelimiterParser;

import java.util.stream.Collectors;

public class CreateCarService implements CreateCarUseCase {
    private final DelimiterParser delimiterParser;

    public CreateCarService(DelimiterParser delimiterParser) {
        this.delimiterParser = delimiterParser;
    }

    @Override
    public Cars process(String data) {
        return delimiterParser.splitToList(data).stream()
                .map(String::trim)
                .map(Car::new)
                .collect(Collectors.collectingAndThen(Collectors.toList(), Cars::new));
    }
}
