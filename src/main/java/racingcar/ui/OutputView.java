package racingcar.ui;

import racingcar.domain.car.Cars;

public interface OutputView {
    void printRaceResult(Cars cars);
    void printWinners(Cars cars);
}

