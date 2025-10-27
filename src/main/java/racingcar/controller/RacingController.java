package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class RacingController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    private final RacingService racingService = new RacingService();

    public void run() {
        String[] carNames = inputView.inputCarNames();
        Cars cars = racingService.createCars(carNames);

        int raceCount = inputView.inputRaceCount();

        outputView.printStartRaceMessage();
        for (int i = 0; i < raceCount; i++) {
            racingService.raceGame(cars);
            outputView.printOnceRaceGameResult(cars);
        }


        List<String> raceWinners = racingService.getRaceWinners(cars);

        outputView.printRaceGameWinners(raceWinners);

    }


}