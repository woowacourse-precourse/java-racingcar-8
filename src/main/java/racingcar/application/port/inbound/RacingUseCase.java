package racingcar.application.port.inbound;

import racingcar.domain.car.Cars;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.TryCount;

public interface RacingUseCase {
    RaceResult process(Cars cars, TryCount tryCount);
}
