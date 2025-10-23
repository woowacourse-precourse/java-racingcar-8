package racingcar.application.service;

import racingcar.application.port.inbound.CreateCarUseCase;
import racingcar.domain.car.Cars;

import java.util.List;

public class CreateCarService implements CreateCarUseCase {

    @Override
    public Cars process(List<String> data) {
        return Cars.fromNames(data);
    }
}
