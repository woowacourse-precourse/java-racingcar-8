package racingcar.application.port.inbound;

import racingcar.domain.car.Cars;
import racingcar.domain.race.RaceResult;

public interface RacingUseCase {
    RaceResult process(Cars cars, int tryCount);
}
