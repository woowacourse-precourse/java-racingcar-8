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

    private static final String START_MESSAGE = "실행 결과";

    public RacingController(CarService carService, InputView inputView, OutputView outputView) {
        this.carService = carService;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void start() {
        String inputCarNames = inputView.inputCarNames();
        int attemptCount = inputView.inputAttemptCount();

        Cars cars = new Cars(inputCarNames);

        System.out.println();
        System.out.println(START_MESSAGE);
        for(int i=0; i<attemptCount; i++) {
            carService.moveCars(cars);
            outputView.currentStatusMessage(cars);
        }

        List<Car> winner = carService.determineWinner(cars);
        outputView.winnerMessage(winner);
    }
}
