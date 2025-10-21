package racingcar.application.port.inbound;

import racingcar.domain.car.Cars;


public interface CreateCarUseCase {
    Cars process(String data);
}
