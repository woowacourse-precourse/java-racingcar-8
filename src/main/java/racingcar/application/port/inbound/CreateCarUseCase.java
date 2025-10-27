package racingcar.application.port.inbound;

import racingcar.domain.car.Cars;
import racingcar.domain.car.Name;

import java.util.List;

public interface CreateCarUseCase {
    Cars process(List<Name> data);
}
