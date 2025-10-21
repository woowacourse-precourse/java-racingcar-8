package racingcar.application.port.inbound;

import racingcar.domain.car.Cars;
import racingcar.interfaces.adapter.outbound.RaceResultDto;

public interface MoveUseCase {
    RaceResultDto process(Cars cars, int tryCount);
}
