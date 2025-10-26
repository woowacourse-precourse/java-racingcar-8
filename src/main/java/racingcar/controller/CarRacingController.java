package racingcar.controller;

import racingcar.domain.RandomNumberGenerator;
import racingcar.util.InputParser;
import racingcar.domain.CarRacingManager;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class CarRacingController {

    public void startRace() {
        List<String> carNames = InputParser.parseSplitNames(InputView.inputCarNames());
        CarRacingManager carRacingManager = new CarRacingManager(carNames);
        RandomNumberGenerator generator = new RandomNumberGenerator();

        String input = InputView.inputTryingCount();
        int rounds = InputParser.parseToPositiveInt(input);

        OutputView.printResultMessage();
        for (int i = 0; i < rounds; i++) {
            carRacingManager.playRound(generator);
            carRacingManager.getCars().forEach(OutputView::printCarStatus);
            OutputView.printEmptyLine();
        }
        OutputView.printWinner(carRacingManager.getWinners());
    }
}
