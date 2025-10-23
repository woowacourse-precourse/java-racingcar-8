package racingcar.application.port.inbound;

import racingcar.domain.car.Cars;

import java.util.List;

public interface CreateCarUseCase {
    Cars process(List<String> data);
}
