package racingcar.controller;

import racingcar.domain.Racing;
import racingcar.handler.InputHandler;

public class RacingCarController {
    public void run() {
        InputHandler inputHandler = new InputHandler();

        var carNames = inputHandler.getCarNames();
        int tryCount = inputHandler.getTryCount();

        Racing racing = new Racing();
        racing.start(carNames, tryCount);
    }
}
