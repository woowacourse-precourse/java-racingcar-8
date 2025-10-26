package racingcar.application.service;

import racingcar.application.port.inbound.CreateCarUseCase;
import racingcar.domain.car.Cars;
import racingcar.domain.car.Name;

import java.util.List;

public class CreateCarService implements CreateCarUseCase {

    @Override
    public Cars process(List<Name> data) {
        return Cars.fromNames(data);
    }
}
