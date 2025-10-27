package racingcar.controller;

import racingcar.model.Car;
import racingcar.service.RacingService;
import racingcar.validator.Validator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingController {

    private static final RacingService racingService = new RacingService();

    public void run() {
        String carNamesInput = InputView.getCarNames();
        List<String> carNames = Validator.validateAndParseCarNames(carNamesInput);
        String trialCountInput = InputView.getTrialCount();
        int trialCount = Validator.validateAndParseTryCount(trialCountInput);

        List<Car> cars = racingService.createCars(carNames);
        OutputView.printFirst();

        for (int i = 0; i < trialCount; i++) {
            racingService.playRound(cars);
            OutputView.printRoundResult(cars);
        }

        List<Car> winners = racingService.getWinners(cars);
        OutputView.printFinalResult(winners);
    }
}
