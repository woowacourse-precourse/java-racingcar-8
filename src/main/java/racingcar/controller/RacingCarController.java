package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.domain.CarsFactory;
import racingcar.domain.MoveNumber;
import racingcar.domain.MoveNumberFactory;
import racingcar.view.CarsOutputView;
import racingcar.view.InputView;
import racingcar.view.OutputView;


public class RacingCarController {
    private final CarsOutputView carsOutputView;

    protected RacingCarController(CarsOutputView carsOutputView) {
        this.carsOutputView = carsOutputView;
    }

    public void run() {
        Cars cars = createCars();
        MoveNumber moveNumber = createMoveNumber();
        outputResult(cars, moveNumber);
    }

    private Cars createCars() {
        return CarsFactory.createCars(InputView.inputCarNames());
    }

    private MoveNumber createMoveNumber() {
        return MoveNumberFactory.createMoveNumber(InputView.inputMoveNumber());
    }

    private void outputResult(Cars cars, MoveNumber moveNumber) {
        OutputView.outputStart();
        cars.registerObserver(carsOutputView);
        cars.moveCars(moveNumber.moveNumber());
        OutputView.outputFinalResult(cars.findWinnerNames());
        InputView.close();
    }
}
