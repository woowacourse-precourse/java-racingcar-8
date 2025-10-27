package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.domain.CarsFactory;
import racingcar.domain.MoveNumber;
import racingcar.domain.MoveNumberFactory;
import racingcar.view.InputView;


public class RacingCarController {
    public void run() {
        Cars cars = createCars();
        MoveNumber moveNumber = createMoveNumber();
    }

    private Cars createCars() {
        return CarsFactory.createCars(InputView.inputCarNames());
    }

    private MoveNumber createMoveNumber() {
        return MoveNumberFactory.createMoveNumber(InputView.inputMoveNumber());
    }
}
