package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.service.CarService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingController {

    private final CarService carService;
    private final InputView inputView;
    private final OutputView outputView;

    public RacingController(CarService carService, InputView inputView, OutputView outputView) {
        this.carService = carService;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void start() {
        String inputCarNames = inputView.inputCarNames();
        int attemptCount = inputView.inputAttemptCount();

        Cars cars = new Cars(inputCarNames);

        for(int i=0; i<attemptCount; i++) {
            carService.moveCars(cars);
            outputView.currentStatusMessage(cars);
        }

        List<Car> winner = carService.determineWinner(cars);
        outputView.winnerMessage(winner);
    }
}
