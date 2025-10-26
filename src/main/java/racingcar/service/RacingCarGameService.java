package racingcar.service;

import racingcar.domain.Cars;

public interface RacingCarGameService {
    void moveCars(Cars cars);
    int getMaxStep(Cars cars);
}