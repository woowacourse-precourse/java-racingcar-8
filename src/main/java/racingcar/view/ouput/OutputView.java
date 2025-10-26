package racingcar.view.ouput;

import racingcar.domain.Cars;

public interface OutputView {
    void printStartMessage();
    void printRoundResult(Cars cars);
    void printFinalResult(Cars cars, int maxStepValue);
}
